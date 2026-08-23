package com.randa.doc;

import com.randa.doc.formats.DocumentFactory;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentEditorTest {

    @Test
    void shouldCreateEverySupportedDocumentType() {
        assertEquals("PDF", DocumentFactory.create("pdf").getType());
        assertEquals("WORD", DocumentFactory.create("word").getType());
        assertEquals("HTML", DocumentFactory.create("html").getType());
    }

    @Test
    void shouldRenderAndSaveEverySupportedFormat() {
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream capturedOutput = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(capturedOutput));
            DocumentEditor editor = new DocumentEditor();
            editor.process("PDF", "Report", "report.pdf");
            editor.process("WORD", "Report", "report.docx");
            editor.process("HTML", "Report", "report.html");
        } finally {
            System.setOut(originalOutput);
        }

        String output = capturedOutput.toString();
        assertTrue(output.contains("[PDF] Rendering content: Report"));
        assertTrue(output.contains("[WORD] Saved as: report.docx"));
        assertTrue(output.contains("[HTML] Saved as: report.html"));
    }

    @Test
    void shouldRejectNullAndUnknownDocumentTypes() {
        assertThrows(IllegalArgumentException.class, () -> DocumentFactory.create(null));
        assertThrows(IllegalArgumentException.class, () -> DocumentFactory.create("TXT"));
    }
}
