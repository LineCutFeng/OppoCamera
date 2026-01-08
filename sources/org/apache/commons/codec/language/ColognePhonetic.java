package org.apache.commons.codec.language;

import java.util.Arrays;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class ColognePhonetic implements StringEncoder {
    private static final char CHAR_IGNORE = '-';
    private static final char[] AEIJOUY = {'A', 'E', 'I', 'J', 'O', 'U', 'Y'};
    private static final char[] CSZ = {'C', 'S', 'Z'};
    private static final char[] FPVW = {'F', 'P', 'V', 'W'};
    private static final char[] GKQ = {'G', 'K', 'Q'};
    private static final char[] CKQ = {'C', 'K', 'Q'};
    private static final char[] AHKLOQRUX = {'A', 'H', 'K', 'L', 'O', 'Q', 'R', 'U', 'X'};
    private static final char[] SZ = {'S', 'Z'};
    private static final char[] AHKOQUX = {'A', 'H', 'K', 'O', 'Q', 'U', 'X'};
    private static final char[] DTX = {'D', 'T', 'X'};

    /* loaded from: classes3.dex */
    public class CologneInputBuffer extends CologneBuffer {
        public CologneInputBuffer(char[] cArr) {
            super(cArr);
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        public char[] copyData(int i, int i2) {
            char[] cArr = new char[i2];
            char[] cArr2 = this.data;
            System.arraycopy(cArr2, (cArr2.length - this.length) + i, cArr, 0, i2);
            return cArr;
        }

        public char getNextChar() {
            return this.data[getNextPos()];
        }

        public int getNextPos() {
            return this.data.length - this.length;
        }

        public char removeNext() {
            this.length--;
            return getNextChar();
        }
    }

    /* loaded from: classes3.dex */
    public class CologneOutputBuffer extends CologneBuffer {
        private char lastCode = IOUtils.DIR_SEPARATOR_UNIX;

        public CologneOutputBuffer(int i) {
            super(i);
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        public char[] copyData(int i, int i2) {
            return Arrays.copyOfRange(this.data, i, i2);
        }

        public void put(char c) {
            if (!(c == '-' || this.lastCode == c || (c == '0' && this.length != 0))) {
                char[] cArr = this.data;
                int i = this.length;
                cArr[i] = c;
                this.length = i + 1;
            }
            this.lastCode = c;
        }
    }

    private static boolean arrayContains(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    private char[] preprocess(String str) {
        char[] charArray = str.toUpperCase(Locale.GERMAN).toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c == 196) {
                charArray[i] = 'A';
            } else if (c == 214) {
                charArray[i] = 'O';
            } else if (c == 220) {
                charArray[i] = 'U';
            }
        }
        return charArray;
    }

    public String colognePhonetic(String str) {
        char c;
        if (str == null) {
            return null;
        }
        CologneInputBuffer cologneInputBuffer = new CologneInputBuffer(preprocess(str));
        CologneOutputBuffer cologneOutputBuffer = new CologneOutputBuffer(cologneInputBuffer.length() * 2);
        char c2 = '-';
        while (!cologneInputBuffer.isEmpty()) {
            char removeNext = cologneInputBuffer.removeNext();
            if (!cologneInputBuffer.isEmpty()) {
                c = cologneInputBuffer.getNextChar();
            } else {
                c = '-';
            }
            if (removeNext >= 'A' && removeNext <= 'Z') {
                if (arrayContains(AEIJOUY, removeNext)) {
                    cologneOutputBuffer.put('0');
                } else if (removeNext == 'B' || (removeNext == 'P' && c != 'H')) {
                    cologneOutputBuffer.put('1');
                } else if ((removeNext == 'D' || removeNext == 'T') && !arrayContains(CSZ, c)) {
                    cologneOutputBuffer.put('2');
                } else if (arrayContains(FPVW, removeNext)) {
                    cologneOutputBuffer.put('3');
                } else if (arrayContains(GKQ, removeNext)) {
                    cologneOutputBuffer.put('4');
                } else if (removeNext == 'X' && !arrayContains(CKQ, c2)) {
                    cologneOutputBuffer.put('4');
                    cologneOutputBuffer.put('8');
                } else if (removeNext == 'S' || removeNext == 'Z') {
                    cologneOutputBuffer.put('8');
                } else if (removeNext == 'C') {
                    if (cologneOutputBuffer.isEmpty()) {
                        if (arrayContains(AHKLOQRUX, c)) {
                            cologneOutputBuffer.put('4');
                        } else {
                            cologneOutputBuffer.put('8');
                        }
                    } else if (arrayContains(SZ, c2) || !arrayContains(AHKOQUX, c)) {
                        cologneOutputBuffer.put('8');
                    } else {
                        cologneOutputBuffer.put('4');
                    }
                } else if (arrayContains(DTX, removeNext)) {
                    cologneOutputBuffer.put('8');
                } else if (removeNext == 'H') {
                    cologneOutputBuffer.put('-');
                } else if (removeNext != 'R') {
                    switch (removeNext) {
                        case 'L':
                            cologneOutputBuffer.put('5');
                            break;
                        case 'M':
                        case 'N':
                            cologneOutputBuffer.put('6');
                            break;
                    }
                } else {
                    cologneOutputBuffer.put('7');
                }
                c2 = removeNext;
            }
        }
        return cologneOutputBuffer.toString();
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) {
        if (obj instanceof String) {
            return encode((String) obj);
        }
        throw new EncoderException("This method's parameter was expected to be of the type " + String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + ".");
    }

    public boolean isEncodeEqual(String str, String str2) {
        return colognePhonetic(str).equals(colognePhonetic(str2));
    }

    /* loaded from: classes3.dex */
    public static abstract class CologneBuffer {
        protected final char[] data;
        protected int length;

        public CologneBuffer(char[] cArr) {
            this.length = 0;
            this.data = cArr;
            this.length = cArr.length;
        }

        public abstract char[] copyData(int i, int i2);

        public boolean isEmpty() {
            if (length() == 0) {
                return true;
            }
            return false;
        }

        public int length() {
            return this.length;
        }

        public String toString() {
            return new String(copyData(0, this.length));
        }

        public CologneBuffer(int i) {
            this.length = 0;
            this.data = new char[i];
            this.length = 0;
        }
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return colognePhonetic(str);
    }
}
