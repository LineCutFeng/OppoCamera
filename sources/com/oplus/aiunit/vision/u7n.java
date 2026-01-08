package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.net.Uri;
import com.oplus.aiunit.vision.it8;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UriNotifier.kt */
@SourceDebugExtension({"SMAP\nUriNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UriNotifier.kt\ncom/oplus/gallery/foundation/database/notifier/UriNotifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1855#2,2:203\n1855#2,2:205\n1#3:207\n*S KotlinDebug\n*F\n+ 1 UriNotifier.kt\ncom/oplus/gallery/foundation/database/notifier/UriNotifier\n*L\n134#1:203,2\n165#1:205,2\n*E\n"})
/* loaded from: classes9.dex */
public final class u7n {
    public static final LinkedHashSet b;
    public static final LinkedHashSet c;

    /* renamed from: a  reason: collision with root package name */
    public static final u7n f10691a = new u7n();
    public static final Lazy d = LazyKt.lazy(b.INSTANCE);
    public static final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: UriNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Set<Uri>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Set<Uri> invoke() {
            return SetsKt.mutableSetOf(jt8.b);
        }
    }

    /* compiled from: UriNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ConcurrentHashMap<Uri, CopyOnWriteArraySet<Function0<? extends Unit>>>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.concurrent.ConcurrentHashMap<android.net.Uri, java.util.concurrent.CopyOnWriteArraySet<kotlin.jvm.functions.Function0<kotlin.Unit>>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<Uri, CopyOnWriteArraySet<Function0<? extends Unit>>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: UriNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerContentObserverDirectly] not support uri:" + this.$uri + " yet!";
        }
    }

    /* compiled from: UriNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<Uri, CopyOnWriteArraySet<Function0<? extends Unit>>> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final CopyOnWriteArraySet<Function0<Unit>> invoke(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "it");
            return new CopyOnWriteArraySet<>();
        }
    }

    /* compiled from: UriNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unregisterContentObserverDirectly] not support uri:" + this.$uri + " yet!";
        }
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet<String> hashSet = it8.b.f5627a;
        linkedHashSet.addAll(hashSet);
        linkedHashSet.addAll(it8.c.b);
        b = linkedHashSet;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.addAll(hashSet);
        linkedHashSet2.addAll(it8.a.b);
        c = linkedHashSet2;
    }

    public static void a() {
        CopyOnWriteArraySet<Function0> copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) d.getValue()).get(jt8.b);
        if (copyOnWriteArraySet != null) {
            for (Function0 function0 : copyOnWriteArraySet) {
                function0.invoke();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f2  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(java.util.LinkedHashMap r8, int r9, int r10) {
        /*
        // Method dump skipped, instructions count: 269
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u7n.b(java.util.LinkedHashMap, int, int):void");
    }

    @SuppressLint({"WrongConstant"})
    public static void c(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str) {
        boolean z;
        Unit unit;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean z2 = false;
        if (uri.getBooleanQueryParameter("no-notify", false)) {
            kg8.b("UriNotifier", 3, "notifyUri, no need notify return. uri:" + uri + " table: " + str);
        } else if (Intrinsics.areEqual(str, "local_media")) {
            if (Intrinsics.areEqual(str, "local_media")) {
                if (contentValues != null) {
                    Set<String> keySet = contentValues.keySet();
                    Intrinsics.checkNotNullExpressionValue(keySet, "keySet(...)");
                    z = false;
                    for (String str2 : keySet) {
                        z2 |= b.contains(str2);
                        z |= c.contains(str2);
                        if (z2 && z) {
                            break;
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    z = false;
                    unit = null;
                }
                if (unit == null) {
                    z2 = true;
                    z = true;
                }
                if (z2) {
                    kg8.b("UriNotifier", 3, "notifyGalleryMediaUri, notify LOCAL_CONTENT_URI");
                    a();
                    contentResolver.notifyChange(jt8.b, (ContentObserver) null, 32768);
                }
                if (z) {
                    kg8.b("UriNotifier", 3, "notifyGalleryMediaUri, notify CLOUD_CONTENT_URI");
                    contentResolver.notifyChange(jt8.c, (ContentObserver) null, 32768);
                }
                if (z || z2) {
                    kg8.E("UriNotifier", "notifyGalleryMediaUri, notify getContentUri");
                    contentResolver.notifyChange(jt8.f6042a, (ContentObserver) null, 32768);
                }
            }
        } else if (Intrinsics.areEqual(str, "local_media_internal")) {
            a();
            contentResolver.notifyChange(uri, (ContentObserver) null, 32768);
        } else {
            contentResolver.notifyChange(uri, (ContentObserver) null, 32768);
        }
    }

    public static void d(Uri uri, Function0 function0) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(function0, "observer");
        if (!((Set) e.getValue()).contains(uri)) {
            kg8.s("UriNotifier", 3, null, new c(uri), 4);
        } else {
            ((CopyOnWriteArraySet) ((ConcurrentHashMap) d.getValue()).computeIfAbsent(uri, new jxm(d.INSTANCE, 1))).add(function0);
        }
    }

    public static void e(Uri uri, Function0 function0) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(function0, "observer");
        if (!((Set) e.getValue()).contains(uri)) {
            kg8.s("UriNotifier", 3, null, new e(uri), 4);
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) d.getValue()).get(uri);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(function0);
        }
    }
}
