package at.favre.tools.apksigner.util;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class FileUtilTest {
    @Rule
    public TemporaryFolder temporaryFolder = new TemporaryFolder();
    private File file;

    @Before
    public void setUp() throws Exception {
        file = temporaryFolder.newFile();
    }

    @Test
    public void createChecksum() throws Exception {
        String s = FileUtil.createChecksum(file, "SHA-256");
        assertNotNull(s);
        assertTrue(s.length() % 2 == 0);
        assertTrue(s.length() > 0);
    }

    @Test
    public void createChecksumMustKeepLeadingZeroBytes() throws Exception {
        // The ASCII content "286" hashes to a SHA-256 digest that begins with a zero byte (0x00).
        // A BigInteger-based hex conversion drops those leading zeros, yielding a 62-char checksum
        // instead of the correct 64-char value. The checksum must match the real hash exactly.
        File f = temporaryFolder.newFile();
        Files.write(f.toPath(), "286".getBytes(StandardCharsets.UTF_8));

        String checksum = FileUtil.createChecksum(f, "SHA-256");

        assertEquals("00328ce57bbc14b33bd6695bc8eb32cdf2fb5f3a7d89ec14a42825e15d39df60", checksum);
        assertEquals(64, checksum.length());
    }

}