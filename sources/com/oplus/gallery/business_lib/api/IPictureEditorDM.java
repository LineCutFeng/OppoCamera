package com.oplus.gallery.business_lib.api;

import android.app.Activity;
import android.net.Uri;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import kotlin.Metadata;

/* compiled from: IPictureEditorDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IPictureEditorDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface IPictureEditorDM {
    void a(Activity activity, Uri uri);

    void b(SelectionActivity selectionActivity, Uri uri);
}
