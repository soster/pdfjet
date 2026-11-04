/**
 *  GenerateICCProfile.java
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

import java.lang.*;
import java.io.*;
import java.util.zip.*;


/**
 *  This program will convert ICC profile binary data file to class that has byte array containing the ICC data.
 *
 */
public class GenerateICCProfile {

    public static void main(String[] args) throws Exception {
        BufferedOutputStream bos1 =
                new BufferedOutputStream(
                        new FileOutputStream("pdfjet/src/pdfjet/ICCBlackScaled.java"));
        BufferedOutputStream bos2 =
                new BufferedOutputStream(
                        new FileOutputStream("net/pdfjet/ICCBlackScaled.cs"));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream(
                        "icc-profiles/sRGB_IEC61966-2-1_black_scaled.icc"));
        int ch;
        while ((ch = bis.read()) != -1) {
            baos.write(ch);
        }
        bis.close();
        byte[] sRGB = baos.toByteArray();

        ByteArrayOutputStream baos2 = new ByteArrayOutputStream();
        DeflaterOutputStream dos =
                new DeflaterOutputStream(baos2, new Deflater());
        dos.write(sRGB, 0, sRGB.length);
        dos.finish();

        byte[] buf = baos2.toByteArray();
        StringBuilder sb = new StringBuilder();

        sb.append("package com.pdfjet;\n\n\n");
        sb.append("public class ICCBlackScaled {\n");
        sb.append("    public static byte[] profile = {\n");
        for (int i = 0; i < buf.length; i++) {
            sb.append("(byte) 0x" + String.format("%02X", buf[i]) + ",\n");
        }
        sb.append("    };\n");
        sb.append("}\n");

        byte[] buf1 = sb.toString().getBytes();
        bos1.write(buf1, 0, buf1.length);
        bos1.flush();
        bos1.close();

        sb.setLength(0);
        sb.append("using System;\n\n\n");
        sb.append("namespace PDFjet.NET {\n");
        sb.append("public class ICCBlackScaled {\n");
        sb.append("    public static byte[] profile = {\n");
        for (int i = 0; i < buf.length; i++) {
            sb.append("(byte) 0x" + String.format("%02X", buf[i]) + ",\n");
        }
        sb.append("    };\n");
        sb.append("}\n");
        sb.append("}   // End of namespace PDFjet.NET");

        byte[] buf2 = sb.toString().getBytes();
        bos2.write(buf2, 0, buf2.length);
        bos2.flush();
        bos2.close();
    }

}   // End of GenerateICCProfile.java
