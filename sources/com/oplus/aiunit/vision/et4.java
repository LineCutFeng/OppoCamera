package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.et4;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: ContentObserverManager.kt */
@SourceDebugExtension({"SMAP\nContentObserverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentObserverManager.kt\ncom/oplus/gallery/foundation/util/systemcore/ContentObserverManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1855#2,2:171\n*S KotlinDebug\n*F\n+ 1 ContentObserverManager.kt\ncom/oplus/gallery/foundation/util/systemcore/ContentObserverManager\n*L\n55#1:171,2\n*E\n"})
/* loaded from: classes9.dex */
public final class et4 {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Uri, a> f3833a = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Uri, a> b = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, CopyOnWriteArraySet<a>> c = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void a(Context context, Uri uri, boolean z, dn9 dn9) {
        ConcurrentHashMap<Uri, a> concurrentHashMap;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        if (z) {
            concurrentHashMap = f3833a;
        } else {
            concurrentHashMap = b;
        }
        a computeIfAbsent = concurrentHashMap.computeIfAbsent(uri, new Function(new gt4(uri, z)) { // from class: com.oplus.aiunit.vision.bt4

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f2510a;

            {
                this.f2510a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Function1 function1 = this.f2510a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (et4.a) function1.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        a aVar = computeIfAbsent;
        c.computeIfAbsent(Integer.valueOf(dn9.hashCode()), new mec(ft4.INSTANCE, 1)).add(aVar);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        synchronized (aVar.d) {
            try {
                Result.Companion companion = Result.Companion;
                if (aVar.d.isEmpty()) {
                    context.getContentResolver().registerContentObserver(aVar.b, aVar.c, aVar);
                }
                aVar.d.put(Integer.valueOf(dn9.hashCode()), dn9);
                kg8.b("ContentObserverManager", 3, "[register] observer=" + dn9 + " to " + aVar);
                Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                if (r5 != null) {
                    kg8.l("ContentObserverManager", 3, "[register] registerContentObserver " + dn9 + " failed. " + aVar + " e: ", r5);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @JvmStatic
    public static final void b(Context context, dn9 dn9) {
        boolean isEmpty;
        ConcurrentHashMap<Uri, a> concurrentHashMap;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        CopyOnWriteArraySet<a> remove = c.remove(Integer.valueOf(dn9.hashCode()));
        if (remove != null) {
            for (a aVar : remove) {
                aVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dn9, "observer");
                synchronized (aVar.d) {
                    if (aVar.d.remove(Integer.valueOf(dn9.hashCode())) != null) {
                        aVar.a(context);
                        kg8.b("ContentObserverManager", 3, "[unregister] " + aVar + " remove observer=" + dn9);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                Intrinsics.checkNotNullParameter(context, "context");
                synchronized (aVar.d) {
                    aVar.a(context);
                    isEmpty = aVar.d.isEmpty();
                }
                if (isEmpty) {
                    if (aVar.c) {
                        concurrentHashMap = f3833a;
                    } else {
                        concurrentHashMap = b;
                    }
                    concurrentHashMap.remove(aVar.b);
                }
            }
        }
    }

    /* compiled from: ContentObserverManager.kt */
    @VisibleForTesting(otherwise = 3)
    @SourceDebugExtension({"SMAP\nContentObserverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentObserverManager.kt\ncom/oplus/gallery/foundation/util/systemcore/ContentObserverManager$Distributor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,170:1\n215#2,2:171\n215#2,2:173\n*S KotlinDebug\n*F\n+ 1 ContentObserverManager.kt\ncom/oplus/gallery/foundation/util/systemcore/ContentObserverManager$Distributor\n*L\n88#1:171,2\n100#1:173,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends dn9 {
        public final Uri b;
        public final boolean c;
        public final HashMap<Integer, dn9> d = new HashMap<>();

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.b = uri;
            this.c = z;
        }

        public final void a(Context context) {
            synchronized (this.d) {
                if (this.d.isEmpty()) {
                    Result.Companion companion = Result.Companion;
                    context.getContentResolver().unregisterContentObserver(this);
                    kg8.b("ContentObserverManager", 3, "[unregister] unregisterContentObserver " + this);
                    Throwable r6 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r6 != null) {
                        kg8.l("ContentObserverManager", 3, "[unregister] unregisterContentObserver " + this + " failed. e: ", r6);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Object obj;
            synchronized (this.d) {
                for (Map.Entry<Integer, dn9> entry : this.d.entrySet()) {
                    dn9 value = entry.getValue();
                    Result.Companion companion = Result.Companion;
                    Handler handler = value.f3342a;
                    if (handler != null) {
                        obj = Boolean.valueOf(handler.post(new ct4(uri, value, z)));
                    } else {
                        value.onChange(z, uri);
                        obj = Unit.INSTANCE;
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(obj));
                    if (r1 != null) {
                        kg8.l("ContentObserverManager", 3, "[onChange] e: ", r1);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // java.lang.Object
        public final String toString() {
            return "Distributor[" + this.b + Soundex.SILENT_MARKER + this.c + Soundex.SILENT_MARKER + this.d.size() + ']';
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Object obj;
            synchronized (this.d) {
                for (Map.Entry<Integer, dn9> entry : this.d.entrySet()) {
                    dn9 value = entry.getValue();
                    Result.Companion companion = Result.Companion;
                    Handler handler = value.f3342a;
                    if (handler != null) {
                        obj = Boolean.valueOf(handler.post(new dt4(value, z)));
                    } else {
                        value.onChange(z);
                        obj = Unit.INSTANCE;
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(obj));
                    if (r1 != null) {
                        kg8.l("ContentObserverManager", 3, "[onChange] e: ", r1);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
