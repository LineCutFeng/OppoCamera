package com.oplus.tblplayer.mediainfo;

import com.oplus.tblplayer.mediainfo.Atom;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.apache.commons.io.FilenameUtils;

/* access modifiers changed from: package-private */
/* loaded from: classes10.dex */
public final class AtomParser {
    public static ByteBuffer fetchBox(SeekableByteChannel seekableByteChannel, Atom atom) {
        seekableByteChannel.position(atom.getOffset());
        return NioUtil.fetchFromChannel(seekableByteChannel, (int) atom.getHeader().getSize());
    }

    @Deprecated
    public static List<Atom> findAllBox(SeekableByteChannel seekableByteChannel, Atom atom, String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList(StringUtil.splitC(str, FilenameUtils.EXTENSION_SEPARATOR)));
        ArrayList arrayList2 = new ArrayList();
        findBox(seekableByteChannel, atom, arrayList, arrayList2);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    @Deprecated
    public static void findBox(SeekableByteChannel seekableByteChannel, Atom atom, List<String> list, Collection<Atom> collection) {
        if (!list.isEmpty()) {
            String remove = list.remove(0);
            for (Atom atom2 : getChildAtoms(seekableByteChannel, atom)) {
                if (remove == null || remove.equals(atom2.getHeader().getFourcc())) {
                    findBox(seekableByteChannel, atom2, list, collection);
                }
            }
            list.add(0, remove);
            return;
        }
        collection.add(atom);
    }

    public static Atom findFirstAtom(String str, List<Atom> list) {
        for (Atom atom : list) {
            if (str.equals(atom.getHeader().getFourcc())) {
                return atom;
            }
        }
        return null;
    }

    @Deprecated
    public static Atom findFirstBox(SeekableByteChannel seekableByteChannel, Atom atom, String str) {
        List<Atom> findAllBox = findAllBox(seekableByteChannel, atom, str);
        if (findAllBox == null || findAllBox.isEmpty()) {
            return null;
        }
        return findAllBox.get(0);
    }

    public static List<Atom> getAtoms(SeekableByteChannel seekableByteChannel, long j, long j2) {
        long j3 = j2 + j;
        seekableByteChannel.position(j);
        ArrayList arrayList = new ArrayList();
        while (j < j3) {
            seekableByteChannel.position(j);
            Atom.Header readAtomHeader = Atom.readAtomHeader(NioUtil.fetchFromChannel(seekableByteChannel, 16));
            if (readAtomHeader == null) {
                break;
            }
            arrayList.add(new Atom(readAtomHeader, j));
            j += readAtomHeader.getSize();
        }
        return arrayList;
    }

    public static List<Atom> getChildAtoms(SeekableByteChannel seekableByteChannel, Atom atom) {
        return getAtoms(seekableByteChannel, atom.getOffset() + ((long) atom.getHeader().headerSize()), atom.getHeader().getBodySize());
    }

    public static Atom getMoov(SeekableByteChannel seekableByteChannel) {
        return findFirstAtom(Atom.TYPE_MOOV, getRootAtoms(seekableByteChannel));
    }

    public static List<Atom> getRootAtoms(SeekableByteChannel seekableByteChannel) {
        return getAtoms(seekableByteChannel, 0, seekableByteChannel.size());
    }
}
