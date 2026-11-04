/**
 *  ToCSharp.java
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
import java.util.*;


/**
 * ToCSharp.java
 *
 * Converts the Java source files to C# source files.
 * The mappings are in java-to-csharp.code
 */
public class ToCSharp {

    public ToCSharp(String fileName) {

        // Load the Java to C# dictionary
        List<Pair> dict = new ArrayList<Pair>();
        try {
            BufferedReader in = new BufferedReader(
                    new FileReader("util/java-to-csharp.code"));
            String line = null;
            while ((line = in.readLine()) != null) {
                if (line.equals("")) continue;
                if (line.startsWith("#")) continue;
                Pair pair = new Pair();
                pair.key = line.substring(0, line.indexOf('='));
                pair.value = line.substring(line.indexOf('=') + 1);
                dict.add(pair);
            }
        } catch (IOException ioe) {
            System.err.println(ioe);
        }

        StringBuffer data  = new StringBuffer();
        try {
            BufferedReader in = new BufferedReader(new FileReader(fileName));
            int ch;
            while ((ch = in.read()) != -1) {
                data.append((char) ch);
            }

            BufferedWriter out = null;
            if (fileName.indexOf('/') != -1) {
                out = new BufferedWriter(new FileWriter(
                        "net" + fileName.substring(
                                fileName.indexOf('/'),
                                fileName.lastIndexOf('.')) + ".cs"));
            } else {
                out = new BufferedWriter(new FileWriter(fileName.substring(
                        0, fileName.lastIndexOf('.')) + ".cs"));
            }

            for (int i = 0; i < dict.size(); i++) {
                Pair pair = dict.get(i);
                searchAndReplace(data, pair.key, pair.value);
            }

            out.write(data.toString(), 0, data.length());
            out.close();

            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Searches the buffer for 'key' and replaces it with 'value'
    private void searchAndReplace(
            StringBuffer buf, String key, String value) {

        String str = buf.toString();
        buf.setLength(0);

        int i = 0;
        int j = 0;

        while (true) {
            j = str.indexOf(key, i);
            if (j == -1) {
                buf.append(str.substring(i));
                break;
            }

            buf.append(str.substring(i, j));
            buf.append(value);

            j += key.length();
            i = j;
        }
    }


    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage:");
            System.err.println("    java ToCSharp Test01.java");
            System.err.println("or:");
            System.err.println("    java ToCSharp com/pdfjet/");
            System.err.println(
                    "To convert all .java files in the com/pdfjet/ directory");
            System.exit(1);
        } else if (args.length == 1) {
            if (args[0].indexOf('/') != -1) {
                File file = new File(args[0]);
                String[] fileNames = file.list(new JavaFilenameFilter());
                for (int i = 0; i < fileNames.length; i++) {
                    if (fileNames[i].equals("PDF.java") ||
                            fileNames[i].equals("Font.java") ||
                            fileNames[i].equals("OpenTypeFont.java") ||
                            fileNames[i].startsWith("Courier") ||
                            fileNames[i].startsWith("Helvetica") ||
                            fileNames[i].startsWith("Times") ||
                            fileNames[i].startsWith("Symbol") ||
                            fileNames[i].startsWith("ZapfDingbats") ||
                            fileNames[i].startsWith("IoStream") ||
                            fileNames[i].startsWith("Salsa20") ||
                            fileNames[i].startsWith("SHA1") ||
                            fileNames[i].startsWith("BMPImage") ||
                            fileNames[i].startsWith("JPEGImage") ||
                            fileNames[i].startsWith("PNGImage") ||
                            fileNames[i].startsWith("Chunk") ||
                            fileNames[i].startsWith("Compressor") ||
                            fileNames[i].startsWith("Decompressor")) {
                        // skip it ...
                    } else {
                        new ToCSharp(args[0] + fileNames[i]);
                    }
                }
            } else {
                new ToCSharp(args[0]);
            }
        }
        System.exit(0);
    }

}   // End of ToCSharp.java


class JavaFilenameFilter implements FilenameFilter {
    public boolean accept(File dir, String name) {
        if (name.endsWith(".java")) {
            return true;
        }
        return false;
    }
}
