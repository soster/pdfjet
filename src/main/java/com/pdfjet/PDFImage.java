/**
 *  PDFImage.java
 *
Copyright (c) 2014 Innovatics Inc.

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

package com.pdfjet;

import java.io.*;


/**
 * Used to create images from pre-processed raw image data files.
 * Please see Example_24.
 *
 * To create raw PDF image data file you can use the script convert-png-to-raw-image.sh
 * On Windows use convert-png-to-raw-image.cmd
 */
public class PDFImage {

    InputStream stream;
    long size;  // The image file size
    int colorComponents;
    int w;      // width
    int h;      // height
    int bitsPerComponent;


    /**
     * Used to construct images from pre-processed raw image data files.
     * 
     * @param path the path to the image file.
     * @throws Exception
     */
    public PDFImage(String path, InputStream stream, long size) throws Exception {
        // The path has the following format:
        // images/mt-map.rbg.640x480x8.raw
        String fileName = path.substring(path.lastIndexOf("/") + 1);
        String[] tokens = fileName.split("\\.");
        String[] dim = tokens[2].split("x");
        this.stream = stream;
        this.size = size;
        this.colorComponents = tokens[1].equals("rgb") ? 3 : 1;
        this.w = Integer.valueOf(dim[0]);
        this.h = Integer.valueOf(dim[1]);
        this.bitsPerComponent = Integer.valueOf(dim[2]);
    }


    protected InputStream getInputStream() {
        return stream;
    }


    protected int getWidth() {
        return this.w;
    }


    protected int getHeight() {
        return this.h;
    }


    protected long getSize() {
        return this.size;
    }


    protected int getColorComponents() {
        return this.colorComponents;
    }


    protected int getBitsPerComponent() {
        return this.bitsPerComponent;
    }

}   // End of PDFImage.java
