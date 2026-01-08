package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DropPanelDialogController.kt */
@SourceDebugExtension({"SMAP\nDropPanelDialogController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropPanelDialogController.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DropPanelDialogController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1864#2,3:173\n1#3:176\n*S KotlinDebug\n*F\n+ 1 DropPanelDialogController.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DropPanelDialogController\n*L\n117#1:173,3\n*E\n"})
/* loaded from: classes8.dex */
public final class sw5 {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f10114a;
    public Function0<Unit> b;

    public sw5(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10114a = fragment;
    }

    public final void a(Bundle bundle, Function3<? super fue, ? super String, ? super String, Unit> function3) {
        shc shc;
        String str;
        if (bundle == null) {
            kg8.K("DropPanelDialogController", "onSelectionFinished resultBundle null", null);
        } else if (this.f10114a.isDetached()) {
            kg8.K("DropPanelDialogController", "fragment isDetach", null);
        } else if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
            kg8.K("DropPanelDialogController", "onSelectionFinished: cancel select items.", null);
        } else if (bundle.getInt("result_type") == 0) {
            fue b = fue.b(bundle.getString("result_data"));
            MediaObject f = b.f();
            if (f instanceof shc) {
                shc = (shc) f;
            } else {
                shc = null;
            }
            if (shc != null) {
                if (!shc.U()) {
                    shc = null;
                }
                if (shc != null) {
                    str = shc.v();
                    kg8.e("DropPanelDialogController", "exist album - targetAlbumName=" + str + ",targetAlbumPath=" + b, null);
                    function3.invoke(b, null, str);
                }
            }
            str = null;
            kg8.e("DropPanelDialogController", "exist album - targetAlbumName=" + str + ",targetAlbumPath=" + b, null);
            function3.invoke(b, null, str);
        } else {
            if (bundle.getInt("result_type") == 2) {
                String string = bundle.getString("result_real_album_name");
                String g = OplusEnvironment.g();
                if (g != null) {
                    if (string != null) {
                        String e = avj.e(null, g, string);
                        kg8.e("DropPanelDialogController", k03.b("create album - targetAlbumName=", string, ",dir=", e), null);
                        function3.invoke(null, e, string);
                    }
                } else {
                    return;
                }
            }
            kg8.K("DropPanelDialogController", "KEY_RESULT_TYPE invalid", null);
        }
    }
}
