package com.oplus.gallery.pictureeditorpage.app.supertext.docconvert;

import androidx.annotation.StringRes;
import com.oplus.gallery.business_lib.supertext.convert.DocumentType;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DocType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/supertext/docconvert/DocType;", "", "panelTitleId", "", "mobileDataConsumeTitleId", "mimeType", "", "loadingTitleId", "type", "Lcom/oplus/gallery/business_lib/supertext/convert/DocumentType;", "(Ljava/lang/String;IIILjava/lang/String;ILcom/oplus/gallery/business_lib/supertext/convert/DocumentType;)V", "getLoadingTitleId", "()I", "getMimeType", "()Ljava/lang/String;", "getMobileDataConsumeTitleId", "getPanelTitleId", "getType", "()Lcom/oplus/gallery/business_lib/supertext/convert/DocumentType;", "PPT", "Word", "Excel", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DocType extends Enum<DocType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DocType[] $VALUES;
    private final int loadingTitleId;
    private final String mimeType;
    private final int mobileDataConsumeTitleId;
    private final int panelTitleId;
    private final DocumentType type;
    public static final DocType PPT = new DocType("PPT", 0, R$string.picture3d_super_text_convert_ppt, R$string.picture3d_super_text_mobile_data_consume_ppt, "application/vnd.ms-powerpoint", R$string.picture3d_super_text_converting_doc_ppt, DocumentType.PPT);
    public static final DocType Word = new DocType("Word", 1, R$string.picture3d_super_text_convert_word, R$string.picture3d_super_text_mobile_data_consume_word, "application/msword", R$string.picture3d_super_text_converting_doc_word, DocumentType.WORD);
    public static final DocType Excel = new DocType("Excel", 2, R$string.picture3d_super_text_convert_excel, R$string.picture3d_super_text_mobile_data_consume_excel, "application/vnd.ms-excel", R$string.picture3d_super_text_converting_doc_excel, DocumentType.EXCEL);

    private static final /* synthetic */ DocType[] $values() {
        return new DocType[]{PPT, Word, Excel};
    }

    static {
        DocType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DocType(@StringRes String str, @StringRes int i, int i2, @StringRes int i3, String str2, int i4, DocumentType documentType) {
        this.panelTitleId = i2;
        this.mobileDataConsumeTitleId = i3;
        this.mimeType = str2;
        this.loadingTitleId = i4;
        this.type = documentType;
    }

    public static EnumEntries<DocType> getEntries() {
        return $ENTRIES;
    }

    public static DocType valueOf(String str) {
        return (DocType) Enum.valueOf(DocType.class, str);
    }

    public static DocType[] values() {
        return (DocType[]) $VALUES.clone();
    }

    public final int getLoadingTitleId() {
        return this.loadingTitleId;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getMobileDataConsumeTitleId() {
        return this.mobileDataConsumeTitleId;
    }

    public final int getPanelTitleId() {
        return this.panelTitleId;
    }

    public final DocumentType getType() {
        return this.type;
    }
}
