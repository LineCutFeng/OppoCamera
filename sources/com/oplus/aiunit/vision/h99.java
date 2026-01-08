package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GrantUriPermission.kt */
@SourceDebugExtension({"SMAP\nGrantUriPermission.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrantUriPermission.kt\ncom/oplus/gallery/foundation/fileaccess/GrantUriPermission\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n13309#2:75\n13310#2:77\n1#3:76\n1855#4,2:78\n*S KotlinDebug\n*F\n+ 1 GrantUriPermission.kt\ncom/oplus/gallery/foundation/fileaccess/GrantUriPermission\n*L\n44#1:75\n44#1:77\n59#1:78,2\n*E\n"})
/* loaded from: classes9.dex */
public final class h99 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4978a;
    public final boolean b = true;
    public final HashSet<Pair<String, Uri>> c = new HashSet<>();

    public h99(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4978a = context;
    }

    public final void a(Uri uri, String... strArr) {
        Object obj;
        int i;
        boolean add;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(strArr, "toPackageList");
        for (String str : strArr) {
            try {
                Result.Companion companion = Result.Companion;
                Context context = this.f4978a;
                if (this.b) {
                    i = 1;
                } else {
                    i = 3;
                }
                context.grantUriPermission(str, uri, i);
                synchronized (this.c) {
                    add = this.c.add(new Pair<>(str, uri));
                }
                obj = Result.m99constructorimpl(Boolean.valueOf(add));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("GrantUriPermission", "grantReadUriPermission failed", r2);
            }
        }
    }

    public final String toString() {
        return lg2.c(new StringBuilder("GrantUriPermission(readOnly="), this.b, ')');
    }
}
