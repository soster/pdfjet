/**
 * GenerateFontCopyright.java
 *
Copyright (c) 2013 Innovatics Inc.

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
*/

package util;

import java.io.*;


public class GenerateFontCopyright {

    public GenerateFontCopyright(String fileName) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));

            if (fileName.endsWith(".java")) {
                bw.write("package com.pdfjet;\n\n");
            }
            else {
                bw.write("using System;\n\n");
                bw.write("namespace PDFjet.NET {\n\n");
            }
            bw.write("class AndroidFontsCopyright {\n\n");
            if (fileName.endsWith(".java")) {
                bw.write("    protected static final String NOTICE = \n\"");
            }
            else {
                bw.write("    internal const String NOTICE = \n\"");
            }
            bw.write("\\n");
            bw.write("-----------------------------------------------------------------------------\\n");
            bw.write("The following PDF object stream contains font from The Android Open Source\\n");
            bw.write("Project:\\n");
            bw.write("\\n");
            bw.write("    http://developer.android.com/index.html\\n");
            bw.write("\\n");
            bw.write("The font was compressed using the RFC 1951 DEFLATE algorithm and it is\\n");
            bw.write("still licensed under its original Apache License, Version 2.0:\\n");
            bw.write("-----------------------------------------------------------------------------\\n");

            FileInputStream fis =
                    new FileInputStream("fonts/Android/NOTICE");
            int ch;
            while ((ch = fis.read()) != -1) {
                if (ch == '\n') {
                    bw.write('\\');
                    bw.write('n');
                }
                else if (ch == '"') {
                    bw.write('\\');
                    bw.write('"');
                }
                else {
                    bw.write(ch);
                }
            }
            fis.close();

            bw.write("-----------------------------------------------------------------------------\\n");
            bw.write("\";");
            bw.write("\n}\n");

            if (fileName.endsWith(".cs")) {
                bw.write("}\n");
            }

            bw.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }


    public static void main(String[] args) {
        new GenerateFontCopyright("pdfjet/src/pdfjet/AndroidFontsCopyright.java");
        new GenerateFontCopyright("net/pdfjet/AndroidFontsCopyright.cs");
    }
}
