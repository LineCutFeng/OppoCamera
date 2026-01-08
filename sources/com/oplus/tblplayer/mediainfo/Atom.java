package com.oplus.tblplayer.mediainfo;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class Atom {
    public static final int DEFINES_LARGE_SIZE = 1;
    public static final int FULL_HEADER_SIZE = 12;
    public static final int HEADER_SIZE = 8;
    public static final int LONG_HEADER_SIZE = 16;
    public static final int MAX_BOX_SIZE = 134217728;
    public static final String TYPE_LPEX = "lpex";
    public static final String TYPE_MOOV = "moov";
    public static final String TYPE_MVHD = "mvhd";
    public static final String TYPE_TITL = "titl";
    private final Header header;
    private final long offset;

    /* loaded from: classes10.dex */
    public static final class Header {
        private static final long MAX_UNSIGNED_INT = 4294967296L;
        private final String fourcc;
        private boolean lng;
        private long size;

        public Header(String str) {
            this.fourcc = str;
        }

        public static Header newHeader(String str, long j, boolean z) {
            Header header = new Header(str);
            header.size = j;
            header.lng = z;
            return header;
        }

        public long getBodySize() {
            return this.size - ((long) headerSize());
        }

        public String getFourcc() {
            return this.fourcc;
        }

        public long getSize() {
            return this.size;
        }

        public int headerSize() {
            if (this.lng || this.size > MAX_UNSIGNED_INT) {
                return 16;
            }
            return 8;
        }

        public void setBodySize(int i) {
            this.size = (long) (headerSize() + i);
        }
    }

    public Atom(Header header, long j) {
        this.header = header;
        this.offset = j;
    }

    public static int parseFullAtomFlags(int i) {
        return i & 16777215;
    }

    public static int parseFullAtomVersion(int i) {
        return (i >> 24) & 255;
    }

    public static Header readAtomHeader(ByteBuffer byteBuffer) {
        boolean z;
        long j = 0;
        while (byteBuffer.remaining() >= 4) {
            j = NioUtil.unsignedInt(byteBuffer.getInt());
            if (j != 0) {
                break;
            }
        }
        if (byteBuffer.remaining() < 4 || (j < 8 && j != 1)) {
            return null;
        }
        String readString = NioUtil.readString(byteBuffer, 4);
        if (j != 1) {
            z = false;
        } else if (byteBuffer.remaining() < 8) {
            return null;
        } else {
            j = byteBuffer.getLong();
            z = true;
        }
        return Header.newHeader(readString, j, z);
    }

    public Header getHeader() {
        return this.header;
    }

    public long getOffset() {
        return this.offset;
    }
}
