package com.oplus.tbl.exoplayer2.extractor.mp4;

import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : COMPATIBLE_BRANDS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) {
        return sniffInternal(extractorInput, true, false);
    }

    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        boolean z6;
        boolean z7;
        long length = extractorInput.getLength();
        long j = -1;
        int i3 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        long j2 = 4096;
        if (i3 != 0 && length <= 4096) {
            j2 = length;
        }
        int i4 = (int) j2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z8 = false;
        int i5 = 0;
        boolean z9 = false;
        while (i5 < i4) {
            parsableByteArray.reset(8);
            byte[] data = parsableByteArray.getData();
            int i6 = z8 ? 1 : 0;
            int i7 = z8 ? 1 : 0;
            int i8 = z8 ? 1 : 0;
            int i9 = z8 ? 1 : 0;
            if (!extractorInput.peekFully(data, i6, 8, true)) {
                break;
            }
            long readUnsignedInt = parsableByteArray.readUnsignedInt();
            int readInt = parsableByteArray.readInt();
            if (readUnsignedInt == 1) {
                extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                parsableByteArray.setLimit(16);
                i = 16;
                readUnsignedInt = parsableByteArray.readLong();
            } else {
                if (readUnsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j) {
                        readUnsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                    }
                }
                i = 8;
            }
            long j3 = (long) i;
            if (readUnsignedInt < j3) {
                return z8;
            }
            i5 += i;
            if (readInt == 1836019574) {
                i4 += (int) readUnsignedInt;
                if (i3 != 0 && ((long) i4) > length) {
                    i4 = (int) length;
                }
            } else if (readInt == 1836019558 || readInt == 1836475768) {
                z4 = z8;
                z3 = true;
                z5 = true;
                break;
            } else {
                if (readInt == 1835295092) {
                    i2 = i3;
                    z9 = true;
                } else {
                    i2 = i3;
                }
                if ((((long) i5) + readUnsignedInt) - j3 >= ((long) i4)) {
                    z5 = false;
                    z4 = false;
                    z3 = true;
                    break;
                }
                int i10 = (int) (readUnsignedInt - j3);
                i5 += i10;
                if (readInt != 1718909296) {
                    z6 = false;
                    if (i10 != 0) {
                        extractorInput.advancePeekPosition(i10);
                    }
                } else if (i10 < 8) {
                    return false;
                } else {
                    parsableByteArray.reset(i10);
                    extractorInput.peekFully(parsableByteArray.getData(), 0, i10);
                    int i11 = i10 / 4;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11) {
                            z7 = z9;
                            break;
                        }
                        if (i12 == 1) {
                            parsableByteArray.skipBytes(4);
                        } else if (isCompatibleBrand(parsableByteArray.readInt(), z2)) {
                            z7 = true;
                            break;
                        }
                        i12++;
                    }
                    if (!z7) {
                        return false;
                    }
                    z6 = false;
                    z9 = z7;
                }
                z8 = z6;
                i3 = i2;
            }
            j = -1;
        }
        boolean z10 = z8 ? 1 : 0;
        Object[] objArr = z8 ? 1 : 0;
        Object[] objArr2 = z8 ? 1 : 0;
        Object[] objArr3 = z8 ? 1 : 0;
        z4 = z10;
        z3 = true;
        z5 = z4;
        if (!z9 || z != z5) {
            return z4;
        }
        return z3;
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) {
        return sniffInternal(extractorInput, false, false);
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput, boolean z) {
        return sniffInternal(extractorInput, false, z);
    }
}
