package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionLabelInterceptor.kt */
@SourceDebugExtension({"SMAP\nAiCompositionLabelInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionLabelInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aicomposition/AiCompositionLabelInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1726#2,3:68\n*S KotlinDebug\n*F\n+ 1 AiCompositionLabelInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aicomposition/AiCompositionLabelInterceptor\n*L\n40#1:68,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ox extends gim {
    public final qlc b;

    /* compiled from: AiCompositionLabelInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $labelIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list) {
            super(0);
            this.$labelIds = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onCheckCondition. labels#[");
            String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$labelIds));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append("] all in blacklist#");
            String arrays2 = Arrays.toString(nx.f7820a);
            Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
            sb.append(arrays2);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ox(qlc qlc, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = qlc;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x002a */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.util.List */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        qlc qlc = this.b;
        Intrinsics.checkNotNull(qlc);
        List m = cjj.m(qlc.w());
        boolean z2 = false;
        if (m == 0 || m.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            m = e01.i().t(qlc, false);
        }
        if (m == 0) {
            m = CollectionsKt.emptyList();
        }
        List<Number> list = m;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Number number : list) {
                if (!ArraysKt.contains(nx.f7820a, number.intValue())) {
                    break;
                }
            }
        }
        z2 = true;
        if (z2) {
            kg8.c("AiCompositionMediaLabelLimitInterceptor", 3, new a(m));
        }
        return !z2;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_ai_composition_image_label_is_not_supported), null, null, 6);
    }
}
