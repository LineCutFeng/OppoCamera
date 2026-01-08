package com.oplus.dmp.sdk.aiask.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.y8b;
import com.oplus.aiunit.vision.ydo;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FileReference.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\b\u0018\u0000 C2\u00020\u0001:\u0002CDB\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0014HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J¥\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0@H\u0016J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\t\u0010B\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 ¨\u0006E"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/FileReference;", "Lcom/oplus/dmp/sdk/aiask/data/Reference;", SearchProtocol.DOC_ID_FIELD_NAME, "", "chunkID", "path", "", "uri", "jumpPosition", "fileNameHighlight", "Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "type", "title", "titleHighlight", "lastModified", "", "size", "source", "thumbnailUri", "fileType", "Lcom/oplus/dmp/sdk/aiask/data/FileReference$FileType;", "contentHighlight", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;ILjava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;JJILjava/lang/String;Lcom/oplus/dmp/sdk/aiask/data/FileReference$FileType;Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;)V", "getChunkID", "()I", "getContentHighlight", "()Lcom/oplus/dmp/sdk/aiask/data/StringHighlight;", "getDocID", "getFileNameHighlight", "getFileType", "()Lcom/oplus/dmp/sdk/aiask/data/FileReference$FileType;", "getJumpPosition", "()Ljava/lang/String;", "getLastModified", "()J", "getPath", "getSize", "getSource", "getThumbnailUri", "getTitle", "getTitleHighlight", "getType", "getUri", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getHighlights", "", "hashCode", "toString", "Companion", "FileType", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FileReference extends Reference {
    public static final Companion Companion = new Companion(null);
    private static final HashMap<String, FileType> fileExtensionTypeMap;
    private final int chunkID;
    private final StringHighlight contentHighlight;
    private final int docID;
    private final StringHighlight fileNameHighlight;
    private final FileType fileType;
    private final String jumpPosition;
    private final long lastModified;
    private final String path;
    private final long size;
    private final int source;
    private final String thumbnailUri;
    private final String title;
    private final StringHighlight titleHighlight;
    private final int type;
    private final String uri;

    /* compiled from: FileReference.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R-\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/FileReference$Companion;", "", "()V", "fileExtensionTypeMap", "Ljava/util/HashMap;", "", "Lcom/oplus/dmp/sdk/aiask/data/FileReference$FileType;", "Lkotlin/collections/HashMap;", "getFileExtensionTypeMap", "()Ljava/util/HashMap;", "getFileExtensionFromUri", "contentResolver", "Landroid/content/ContentResolver;", "uri", "Landroid/net/Uri;", "path", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getFileExtensionFromUri(ContentResolver contentResolver, Uri uri, String str) {
            String extensionFromMimeType;
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(str, "path");
            int i = StringsKt__StringsKt.lastIndexOf$default(str, (char) FilenameUtils.EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
            if (i != -1) {
                String substring = str.substring(i + 1);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                return substring;
            }
            String type = contentResolver.getType(uri);
            if (type == null || (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type)) == null) {
                return null;
            }
            return extensionFromMimeType;
        }

        public final HashMap<String, FileType> getFileExtensionTypeMap() {
            return FileReference.fileExtensionTypeMap;
        }

        private Companion() {
        }
    }

    /* compiled from: FileReference.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/FileReference$FileType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TYPE_DOC", "TYPE_PDF", "TYPE_PPT", "TYPE_TXT", "TYPE_EXCEL", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FileType extends Enum<FileType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FileType[] $VALUES;
        private final int value;
        public static final FileType TYPE_DOC = new FileType("TYPE_DOC", 0, 0);
        public static final FileType TYPE_PDF = new FileType("TYPE_PDF", 1, 1);
        public static final FileType TYPE_PPT = new FileType("TYPE_PPT", 2, 2);
        public static final FileType TYPE_TXT = new FileType("TYPE_TXT", 3, 3);
        public static final FileType TYPE_EXCEL = new FileType("TYPE_EXCEL", 4, 4);

        private static final /* synthetic */ FileType[] $values() {
            return new FileType[]{TYPE_DOC, TYPE_PDF, TYPE_PPT, TYPE_TXT, TYPE_EXCEL};
        }

        static {
            FileType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FileType(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<FileType> getEntries() {
            return $ENTRIES;
        }

        public static FileType valueOf(String str) {
            return (FileType) Enum.valueOf(FileType.class, str);
        }

        public static FileType[] values() {
            return (FileType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    static {
        FileType fileType = FileType.TYPE_DOC;
        Pair pair = TuplesKt.to("doc", fileType);
        Pair pair2 = TuplesKt.to("docx", fileType);
        FileType fileType2 = FileType.TYPE_PPT;
        Pair pair3 = TuplesKt.to("ppt", fileType2);
        Pair pair4 = TuplesKt.to("pptx", fileType2);
        FileType fileType3 = FileType.TYPE_EXCEL;
        fileExtensionTypeMap = MapsKt.hashMapOf(pair, pair2, pair3, pair4, TuplesKt.to("xls", fileType3), TuplesKt.to("xlsx", fileType3), TuplesKt.to("pdf", FileType.TYPE_PDF), TuplesKt.to("txt", FileType.TYPE_TXT));
    }

    public /* synthetic */ FileReference(int i, int i2, String str, String str2, String str3, StringHighlight stringHighlight, int i3, String str4, StringHighlight stringHighlight2, long j, long j2, int i4, String str5, FileType fileType, StringHighlight stringHighlight3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? -1 : i2, str, str2, str3, (i5 & 32) != 0 ? null : stringHighlight, i3, str4, (i5 & 256) != 0 ? null : stringHighlight2, j, j2, (i5 & 2048) != 0 ? -1 : i4, (i5 & 4096) != 0 ? "" : str5, (i5 & 8192) != 0 ? FileType.TYPE_TXT : fileType, (i5 & 16384) != 0 ? null : stringHighlight3);
    }

    public final int component1() {
        return this.docID;
    }

    public final long component10() {
        return this.lastModified;
    }

    public final long component11() {
        return this.size;
    }

    public final int component12() {
        return this.source;
    }

    public final String component13() {
        return this.thumbnailUri;
    }

    public final FileType component14() {
        return this.fileType;
    }

    public final StringHighlight component15() {
        return this.contentHighlight;
    }

    public final int component2() {
        return this.chunkID;
    }

    public final String component3() {
        return this.path;
    }

    public final String component4() {
        return this.uri;
    }

    public final String component5() {
        return this.jumpPosition;
    }

    public final StringHighlight component6() {
        return this.fileNameHighlight;
    }

    public final int component7() {
        return this.type;
    }

    public final String component8() {
        return this.title;
    }

    public final StringHighlight component9() {
        return this.titleHighlight;
    }

    public final FileReference copy(int i, int i2, String str, String str2, String str3, StringHighlight stringHighlight, int i3, String str4, StringHighlight stringHighlight2, long j, long j2, int i4, String str5, FileType fileType, StringHighlight stringHighlight3) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "uri");
        Intrinsics.checkNotNullParameter(str3, "jumpPosition");
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "thumbnailUri");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        return new FileReference(i, i2, str, str2, str3, stringHighlight, i3, str4, stringHighlight2, j, j2, i4, str5, fileType, stringHighlight3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileReference)) {
            return false;
        }
        FileReference fileReference = (FileReference) obj;
        if (this.docID == fileReference.docID && this.chunkID == fileReference.chunkID && Intrinsics.areEqual(this.path, fileReference.path) && Intrinsics.areEqual(this.uri, fileReference.uri) && Intrinsics.areEqual(this.jumpPosition, fileReference.jumpPosition) && Intrinsics.areEqual(this.fileNameHighlight, fileReference.fileNameHighlight) && this.type == fileReference.type && Intrinsics.areEqual(this.title, fileReference.title) && Intrinsics.areEqual(this.titleHighlight, fileReference.titleHighlight) && this.lastModified == fileReference.lastModified && this.size == fileReference.size && this.source == fileReference.source && Intrinsics.areEqual(this.thumbnailUri, fileReference.thumbnailUri) && this.fileType == fileReference.fileType && Intrinsics.areEqual(this.contentHighlight, fileReference.contentHighlight)) {
            return true;
        }
        return false;
    }

    public final int getChunkID() {
        return this.chunkID;
    }

    public final StringHighlight getContentHighlight() {
        return this.contentHighlight;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public int getDocID() {
        return this.docID;
    }

    public final StringHighlight getFileNameHighlight() {
        return this.fileNameHighlight;
    }

    public final FileType getFileType() {
        return this.fileType;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.AbsHighlight
    public List<StringHighlight> getHighlights() {
        ArrayList arrayList = new ArrayList();
        StringHighlight stringHighlight = this.contentHighlight;
        if (stringHighlight != null) {
            arrayList.add(stringHighlight);
        }
        return arrayList;
    }

    public final String getJumpPosition() {
        return this.jumpPosition;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getThumbnailUri() {
        return this.thumbnailUri;
    }

    public final String getTitle() {
        return this.title;
    }

    public final StringHighlight getTitleHighlight() {
        return this.titleHighlight;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.jumpPosition, nl.b(this.uri, nl.b(this.path, l65.a(this.chunkID, Integer.hashCode(this.docID) * 31, 31), 31), 31), 31);
        StringHighlight stringHighlight = this.fileNameHighlight;
        int i3 = 0;
        if (stringHighlight == null) {
            i = 0;
        } else {
            i = stringHighlight.hashCode();
        }
        int b2 = nl.b(this.title, l65.a(this.type, (b + i) * 31, 31), 31);
        StringHighlight stringHighlight2 = this.titleHighlight;
        if (stringHighlight2 == null) {
            i2 = 0;
        } else {
            i2 = stringHighlight2.hashCode();
        }
        int hashCode = (this.fileType.hashCode() + nl.b(this.thumbnailUri, l65.a(this.source, u8b.a(this.size, u8b.a(this.lastModified, (b2 + i2) * 31, 31), 31), 31), 31)) * 31;
        StringHighlight stringHighlight3 = this.contentHighlight;
        if (stringHighlight3 != null) {
            i3 = stringHighlight3.hashCode();
        }
        return hashCode + i3;
    }

    public String toString() {
        int i = this.docID;
        int i2 = this.chunkID;
        String str = this.path;
        String str2 = this.uri;
        String str3 = this.jumpPosition;
        StringHighlight stringHighlight = this.fileNameHighlight;
        int i3 = this.type;
        String str4 = this.title;
        StringHighlight stringHighlight2 = this.titleHighlight;
        long j = this.lastModified;
        long j2 = this.size;
        int i4 = this.source;
        String str5 = this.thumbnailUri;
        FileType fileType = this.fileType;
        StringHighlight stringHighlight3 = this.contentHighlight;
        StringBuilder a2 = bl2.a("FileReference(docID=", i, ", chunkID=", i2, ", path=");
        ydo.a(a2, str, ", uri=", str2, ", jumpPosition=");
        a2.append(str3);
        a2.append(", fileNameHighlight=");
        a2.append(stringHighlight);
        a2.append(", type=");
        y8b.a(a2, i3, ", title=", str4, ", titleHighlight=");
        a2.append(stringHighlight2);
        a2.append(", lastModified=");
        a2.append(j);
        ogc.b(a2, ", size=", j2, ", source=");
        y8b.a(a2, i4, ", thumbnailUri=", str5, ", fileType=");
        a2.append(fileType);
        a2.append(", contentHighlight=");
        a2.append(stringHighlight3);
        a2.append(")");
        return a2.toString();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileReference(int i, int i2, String str, String str2, String str3, StringHighlight stringHighlight, int i3, String str4, StringHighlight stringHighlight2, long j, long j2, int i4, String str5, FileType fileType, StringHighlight stringHighlight3) {
        super(QueryScope.DOCUMENT, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "uri");
        Intrinsics.checkNotNullParameter(str3, "jumpPosition");
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(str5, "thumbnailUri");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        this.docID = i;
        this.chunkID = i2;
        this.path = str;
        this.uri = str2;
        this.jumpPosition = str3;
        this.fileNameHighlight = stringHighlight;
        this.type = i3;
        this.title = str4;
        this.titleHighlight = stringHighlight2;
        this.lastModified = j;
        this.size = j2;
        this.source = i4;
        this.thumbnailUri = str5;
        this.fileType = fileType;
        this.contentHighlight = stringHighlight3;
    }
}
