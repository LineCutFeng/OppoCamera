package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpecificEditViewAction.kt */
@SourceDebugExtension({"SMAP\nSpecificEditViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecificEditViewAction.kt\ncom/oplus/gallery/photoeditor/viewaction/SpecificEditViewAction\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,118:1\n29#2:119\n*S KotlinDebug\n*F\n+ 1 SpecificEditViewAction.kt\ncom/oplus/gallery/photoeditor/viewaction/SpecificEditViewAction\n*L\n82#1:119\n*E\n"})
/* loaded from: classes10.dex */
public final class j3l extends zo1<Bundle> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j3l(PhotoEditorActivity photoEditorActivity, l6b l6b) {
        super(photoEditorActivity, l6b);
        Intrinsics.checkNotNullParameter(photoEditorActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return "SpecificEditViewAction";
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        boolean z;
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String stringExtra = ka7.f6245a.getStringExtra("edit_skill");
        if (stringExtra == null || stringExtra.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = (!PhotoEditorType.NORMAL.getTag().equals(stringExtra)) & (!z);
        if (z2) {
            i(intent);
        }
        return z2;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.e = true;
    }

    @Override // com.oplus.aiunit.vision.zo1
    public final Bundle j(Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        boolean b = p7b.b("editor_from_photo", false, intent);
        Object g = p7b.g(intent, "editor_image_uri");
        boolean z = !b;
        boolean b2 = p7b.b("support_loss_less_cache", false, intent);
        String str2 = null;
        if (g == null) {
            if (z) {
                if (Intrinsics.areEqual(p7b.g(intent, "edit_skill"), "aiidphoto")) {
                    g = (Uri) p7b.f(intent, "aiidphotouri");
                } else {
                    g = intent.getData();
                }
                str = null;
            } else {
                String g2 = p7b.g(intent, "editor_media_item_path");
                String g3 = p7b.g(intent, "editor_image_uri");
                if (g3 != null) {
                    Uri parse = Uri.parse(g3);
                    str = g2;
                    g = parse;
                } else {
                    str = g2;
                    g = null;
                }
            }
            if (g != null) {
                str2 = str;
            } else {
                kg8.K("SpecificEditViewAction", "[startPhotoEditorPage] No image file detected for edit, intent is " + intent, null);
                int i = R$string.picture3d_exit_photoeditor_with_empty_photo_list;
                Toast toast = kim.f6341a;
                if (toast != null) {
                    toast.cancel();
                    kim.f6341a = null;
                }
                kim.c(i);
                this.f4198a.finish();
                return null;
            }
        }
        String g4 = p7b.g(intent, "media_model_type");
        Bundle bundle = new Bundle();
        bundle.putString("editor_image_uri", g.toString());
        bundle.putString("editor_media_item_path", str2);
        bundle.putBoolean("is_from_external", z);
        bundle.putString("media_model_type", g4);
        bundle.putBoolean("support_loss_less_cache", b2);
        String g5 = p7b.g(intent, "invoker");
        if (g5 != null) {
            Intrinsics.checkNotNull(g5);
            bundle.putString("invoker", g5);
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundle.putAll(extras);
        }
        return bundle;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.zo1
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (bundle2 == null) {
            kg8.o("SpecificEditViewAction", "[startPhotoEditorPage] data is null,return ", null);
        } else {
            f(bundle2, "router://picture3d/photoeditor_fragment");
        }
    }
}
