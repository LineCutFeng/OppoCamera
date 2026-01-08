package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DirectResolveInfoLoader.kt */
/* loaded from: classes10.dex */
public final class pj5 {

    /* renamed from: a  reason: collision with root package name */
    public final qsb f8526a;
    public final iwh b;

    /* compiled from: DirectResolveInfoLoader.kt */
    /* loaded from: classes10.dex */
    public final class a implements ecb<ys> {

        /* renamed from: a  reason: collision with root package name */
        public final Intent f8527a;
        public final ResolveInfo b;
        public final ShortcutInfo c;
        public final String d;
        public final /* synthetic */ pj5 e;

        public a(pj5 pj5, Intent intent, ResolveInfo resolveInfo, ShortcutInfo shortcutInfo, String str) {
            Intrinsics.checkNotNullParameter(intent, "originIntent");
            Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
            this.e = pj5;
            this.f8527a = intent;
            this.b = resolveInfo;
            this.c = shortcutInfo;
            this.d = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00f4  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00fd  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x0106  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x0109  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x014e  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x0153  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x0169  */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.ys e(com.oplus.aiunit.vision.fcb r13) {
            /*
            // Method dump skipped, instructions count: 403
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pj5.a.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }
    }

    public pj5(Context context) {
        this.f8526a = new qsb(context);
        iwh d = hwh.d(tb5.f10271a, 3, null, 2);
        this.b = d;
        d.f7848a = "DirectResolveInfoLoader";
        d.m();
    }

    public final void a(Intent intent, ResolveInfo resolveInfo, ShortcutInfo shortcutInfo, String str, vz9 vz9) {
        Intrinsics.checkNotNullParameter(intent, "originIntent");
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(vz9, "futureListener");
        this.b.i(new a(this, intent, resolveInfo, shortcutInfo, str), vz9);
    }
}
