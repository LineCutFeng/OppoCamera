package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DataSourceComparator.kt */
/* loaded from: classes8.dex */
public final class c65 {

    /* compiled from: DataSourceComparator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $editSkill;
        final /* synthetic */ fue $sourceAlbumPath;
        final /* synthetic */ fue $targetAlbumPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fue fue, fue fue2, String str) {
            super(0);
            this.$sourceAlbumPath = fue;
            this.$targetAlbumPath = fue2;
            this.$editSkill = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isNeedNewDataSource, sourceAlbumPath = " + this.$sourceAlbumPath + ", targetAlbumPath = " + this.$targetAlbumPath + ", editSkill = " + this.$editSkill;
        }
    }

    /* compiled from: DataSourceComparator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAlbumSuffixSame;
        final /* synthetic */ boolean $isSourceAlbumContainTargetAlbum;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, boolean z2) {
            super(0);
            this.$isSourceAlbumContainTargetAlbum = z;
            this.$isAlbumSuffixSame = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isNeedNewDataSource, isSourceContainTarget=" + this.$isSourceAlbumContainTargetAlbum + ",isSameAlbumSuffix=" + this.$isAlbumSuffixSame;
        }
    }

    public static boolean a(fue fue, String str) {
        return Intrinsics.areEqual(b2l.a(fue, "FilterLocal").toString(), str);
    }

    public static boolean b(fue fue, fue fue2, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(fue, "sourceAlbumPath");
        Intrinsics.checkNotNullParameter(fue2, "targetAlbumPath");
        kg8.i("DataSourceComparator", new a(fue, fue2, str), 2);
        String fue3 = fue2.toString();
        Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
        String fue4 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue4, "toString(...)");
        boolean z4 = StringsKt__StringsKt.contains$default(fue3, fue4, false, 2, (Object) null);
        boolean areEqual = Intrinsics.areEqual(fue.b, fue2.b);
        kg8.i("DataSourceComparator", new b(z4, areEqual), 2);
        String fue5 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue5, "toString(...)");
        fue fue6 = t1l.O0;
        boolean z5 = false;
        if (Intrinsics.areEqual(fue6.toString(), fue5) || a(fue6, fue5) || a(t1l.P0, fue5) || a(t1l.Q0, fue5)) {
            z = true;
        } else {
            z = false;
        }
        boolean areEqual2 = Intrinsics.areEqual(y1l.b.toString(), fue5);
        fue fue7 = t1l.T0;
        if (Intrinsics.areEqual(fue7.toString(), fue5) || a(fue7, fue5) || Intrinsics.areEqual(t1l.u0.toString(), fue5) || Intrinsics.areEqual(t1l.v0.toString(), fue5)) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean areEqual3 = Intrinsics.areEqual(t1l.G1.toString(), fue5);
        if (z || areEqual2 || z2 || areEqual3) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3 && !z4 && !areEqual) {
            return true;
        }
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        Iterator<ymc> it = j45.f.values().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().d(fue)) {
                    z5 = true;
                    break;
                }
            } else {
                break;
            }
        }
        return !z5;
    }
}
