package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.os.Bundle;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.beauty.data.InputFuncType;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautySupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nBeautySupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautySupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautySupportCheckStrategy$getInterceptors$lowResolutionToastInterceptor$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1726#2,3:171\n1747#2,3:174\n*S KotlinDebug\n*F\n+ 1 BeautySupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautySupportCheckStrategy$getInterceptors$lowResolutionToastInterceptor$1\n*L\n122#1:171,3\n144#1:174,3\n*E\n"})
/* loaded from: classes10.dex */
public final class l02 extends gim {
    public final /* synthetic */ k02 b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l02(Function1<? super NotificationAction, Unit> function1, k02 k02) {
        super(function1);
        this.b = k02;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        ng5.a aVar;
        List<Rect> list;
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        k02 k02 = this.b;
        if (!((Boolean) k02.d.getValue()).booleanValue() || k02.b == InputFuncType.AI_PHOTO) {
            return true;
        }
        ng5 ng5 = k02.f6106a;
        if (ng5 instanceof ng5.a) {
            aVar = (ng5.a) ng5;
        } else {
            aVar = null;
        }
        if (!(aVar == null || (list = aVar.b) == null)) {
            List<Rect> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (Rect rect : list2) {
                    if (rect.width() <= 150 || rect.height() <= 180) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        ng5.a aVar;
        List<Rect> list;
        int i;
        boolean z;
        k02 k02 = this.b;
        qlc invoke = k02.c.invoke();
        ng5 ng5 = k02.f6106a;
        if (ng5 instanceof ng5.a) {
            aVar = (ng5.a) ng5;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            list = aVar.b;
        } else {
            list = null;
        }
        boolean z2 = false;
        if (invoke != null && invoke.R() > 0 && invoke.y() > 0 && list != null) {
            List<Rect> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (Rect rect : list2) {
                    if ((((float) rect.width()) * 1.0f) / ((float) invoke.R()) < 0.05f || (((float) rect.height()) * 1.0f) / ((float) invoke.y()) < 0.05f) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (!z) {
                        break;
                    }
                }
            }
            z2 = true;
        }
        if (z2) {
            i = R$string.picture3d_editor_text_beauty_pic_the_face_is_too_small;
        } else {
            i = R$string.picture3d_editor_text_beauty_pic_resolution_is_too_low;
        }
        return new NotificationAction.ToastAction(Integer.valueOf(i), null, null, 6);
    }
}
