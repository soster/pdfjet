/**
 *  RGB.java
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

package com.pdfjet;


/**
 *  Used to specify the pen and brush colors. In new code please use the Color class - it contains a lot more predefined values that are W3C compliant.
 *
 *
 */
public class RGB {
    public static final float[] BLACK = {0.0f, 0.0f, 0.0f};
    public static final float[] WHITE = {1.0f, 1.0f, 1.0f};

    public static final float[] RED = {1.0f, 0.0f, 0.0f};
    public static final float[] GREEN = {0.0f, 1.0f, 0.0f};
    public static final float[] BLUE = {0.0f, 0.0f, 1.0f};

    public static final float[] YELLOW = {1.0f, 1.0f, 0.0f};
    public static final float[] CYAN = {0.0f, 1.0f, 1.0f};
    public static final float[] MAGENTA = {1.0f, 0.0f, 1.0f};

    public static final float[] LIGHT_GRAY = {0.75f, 0.75f, 0.75f};
    public static final float[] GRAY = {0.5f, 0.5f, 0.5f};
    public static final float[] DARK_GRAY = {0.25f, 0.25f, 0.25f};

    public static final float[] LIGHT_GREY = {0.75f, 0.75f, 0.75f};
    public static final float[] GREY = {0.5f, 0.5f, 0.5f};
    public static final float[] DARK_GREY = {0.25f, 0.25f, 0.25f};

    public static final float[] OLD_GLORY_BLUE = {0.0f, 49.0f/255.0f, 104.0f/255.0f};
    public static final float[] OLD_GLORY_RED = {191.0f/255.0f, 10.0f/255.0f, 48.0f/255.0f};
}
