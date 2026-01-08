package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditShortcutAccessibilityUtils.kt */
/* loaded from: classes8.dex */
public final class d36 {

    /* compiled from: EditShortcutAccessibilityUtils.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3101a;

        static {
            int[] iArr = new int[EditGroupType.values().length];
            try {
                iArr[EditGroupType.My.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditGroupType.MediaType.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3101a = iArr;
        }
    }

    @JvmStatic
    public static final void a(View view, boolean z, String str, boolean z2, int i) {
        Context context;
        Intrinsics.checkNotNullParameter(str, "name");
        if (view != null && (context = view.getContext()) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new e36(z, z2, context, i, str, view, null), 3, null);
        }
    }
}
