package com.oplus.tblplayer.mediainfo;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class Mp4Util {
    private static final String TAG = "Mp4Util";

    public static long getCreationTime(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long creationTime = getCreationTime(NioUtil.wrapFileChannel(fileInputStream));
            fileInputStream.close();
            return creationTime;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String getLivePhotoExtension(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String livePhotoExtension = getLivePhotoExtension(NioUtil.wrapFileChannel(fileInputStream));
            fileInputStream.close();
            return livePhotoExtension;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String getTitle(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String title = getTitle(new FileChannelWrapper(fileInputStream.getChannel()));
            fileInputStream.close();
            return title;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void modifyCreationTime(File file, long j) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            modifyCreationTime(NioUtil.wrapFileChannel(randomAccessFile), j);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long getCreationTime(SeekableByteChannel seekableByteChannel) {
        long j;
        try {
            Atom moov = AtomParser.getMoov(seekableByteChannel);
            if (moov != null) {
                ByteBuffer fetchBox = AtomParser.fetchBox(seekableByteChannel, moov);
                int sundaySearchStrByStr = NioUtil.sundaySearchStrByStr(NioUtil.toArray(fetchBox), NioUtil.getBytes(Atom.TYPE_MVHD));
                if (sundaySearchStrByStr >= 0) {
                    fetchBox.position(sundaySearchStrByStr + 1);
                    int parseFullAtomVersion = Atom.parseFullAtomVersion(fetchBox.getInt());
                    if (parseFullAtomVersion == 0) {
                        j = TimeUtil.fromMovTime(fetchBox.getInt());
                        TimeUtil.fromMovTime(fetchBox.getInt());
                    } else if (parseFullAtomVersion == 1) {
                        j = TimeUtil.fromMovTime((int) fetchBox.getLong());
                        TimeUtil.fromMovTime((int) fetchBox.getLong());
                    } else {
                        throw new IOException("Unsupported version");
                    }
                    return j;
                }
                throw new IOException("Failed to find mvhd box.");
            }
            throw new IOException("Failed to find moov box.");
        } finally {
            NioUtil.closeQuietly(seekableByteChannel);
        }
    }

    public static String getLivePhotoExtension(File file, long j) {
        return getLivePhotoExtension(file, j, Long.MAX_VALUE);
    }

    public static String getTitle(SeekableByteChannel seekableByteChannel) {
        try {
            Atom moov = AtomParser.getMoov(seekableByteChannel);
            if (moov != null) {
                Atom findFirstAtom = AtomParser.findFirstAtom(Atom.TYPE_TITL, AtomParser.getChildAtoms(seekableByteChannel, moov));
                if (findFirstAtom != null) {
                    ByteBuffer fetchBox = AtomParser.fetchBox(seekableByteChannel, findFirstAtom);
                    fetchBox.position(findFirstAtom.getHeader().headerSize());
                    return NioUtil.readString(fetchBox, fetchBox.remaining());
                }
                NioUtil.closeQuietly(seekableByteChannel);
                return null;
            }
            throw new IOException("Failed to find moov box.");
        } finally {
            NioUtil.closeQuietly(seekableByteChannel);
        }
    }

    public static void modifyCreationTime(SeekableByteChannel seekableByteChannel, long j) {
        try {
            Atom moov = AtomParser.getMoov(seekableByteChannel);
            if (moov != null) {
                ByteBuffer fetchBox = AtomParser.fetchBox(seekableByteChannel, moov);
                int sundaySearchStrByStr = NioUtil.sundaySearchStrByStr(NioUtil.toArray(fetchBox), NioUtil.getBytes(Atom.TYPE_MVHD));
                if (sundaySearchStrByStr >= 0) {
                    int i = sundaySearchStrByStr + 1;
                    fetchBox.position(i);
                    int parseFullAtomVersion = Atom.parseFullAtomVersion(fetchBox.getInt());
                    ByteBuffer allocate = ByteBuffer.allocate(parseFullAtomVersion == 0 ? 8 : 16);
                    if (parseFullAtomVersion == 0) {
                        allocate.putInt(TimeUtil.toMovTime(j));
                        allocate.putInt(TimeUtil.toMovTime(j));
                    } else if (parseFullAtomVersion == 1) {
                        allocate.putLong((long) TimeUtil.toMovTime(j));
                        allocate.putLong((long) TimeUtil.toMovTime(j));
                    } else {
                        throw new IOException("Unsupported version");
                    }
                    allocate.flip();
                    seekableByteChannel.position(moov.getOffset() + ((long) i) + 4);
                    seekableByteChannel.write(allocate);
                    return;
                }
                throw new IOException("Failed to find mvhd box.");
            }
            throw new IOException("Failed to find moov box.");
        } finally {
            NioUtil.closeQuietly(seekableByteChannel);
        }
    }

    public static String getLivePhotoExtension(File file, long j, long j2) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String livePhotoExtension = getLivePhotoExtension(new OffsetChannelWrapper(NioUtil.wrapFileChannel(fileInputStream), j, j2));
            fileInputStream.close();
            return livePhotoExtension;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String getLivePhotoExtension(ByteArrayInputStream byteArrayInputStream) {
        if (byteArrayInputStream != null && byteArrayInputStream.available() != 0) {
            return getLivePhotoExtension(NioUtil.wrapByteArrayChannel(byteArrayInputStream));
        }
        throw new IOException("Input stream is illegal.");
    }

    public static String getLivePhotoExtension(SeekableByteChannel seekableByteChannel) {
        try {
            Atom moov = AtomParser.getMoov(seekableByteChannel);
            if (moov != null) {
                Atom findFirstAtom = AtomParser.findFirstAtom(Atom.TYPE_LPEX, AtomParser.getChildAtoms(seekableByteChannel, moov));
                if (findFirstAtom != null) {
                    ByteBuffer fetchBox = AtomParser.fetchBox(seekableByteChannel, findFirstAtom);
                    fetchBox.position(findFirstAtom.getHeader().headerSize());
                    String readString = NioUtil.readString(fetchBox, 18);
                    if (StringUtil.isEmpty(readString)) {
                        throw new IOException("Failed to find lpex data.");
                    } else if (readString.equals("LivePhotoExtension")) {
                        return NioUtil.readString(fetchBox, fetchBox.remaining());
                    }
                }
                NioUtil.closeQuietly(seekableByteChannel);
                return null;
            }
            throw new IOException("Failed to find moov box.");
        } finally {
            NioUtil.closeQuietly(seekableByteChannel);
        }
    }
}
