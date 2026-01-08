package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.UiThread;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FileProcessTaskBuilder.kt */
@SourceDebugExtension({"SMAP\nFileProcessTaskBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileProcessTaskBuilder.kt\ncom/oplus/gallery/business_lib/fileprocessor/builder/FileProcessTaskBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1855#2,2:136\n*S KotlinDebug\n*F\n+ 1 FileProcessTaskBuilder.kt\ncom/oplus/gallery/business_lib/fileprocessor/builder/FileProcessTaskBuilder\n*L\n89#1:136,2\n*E\n"})
/* loaded from: classes8.dex */
public final class yv7 {
    public static final HashMap<Integer, doa> h;

    /* renamed from: a  reason: collision with root package name */
    public final List<fue> f12729a;
    public final y18 b;
    public final FileProcessScene c;
    public final WeakReference<Activity> d;
    public final ArrayList e = new ArrayList();
    public boolean f = true;
    public by2 g;

    /* compiled from: FileProcessTaskBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "build taskTypes is null or empty, return null";
        }
    }

    /* compiled from: FileProcessTaskBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "activityRef get null , return null";
        }
    }

    static {
        HashMap<Integer, doa> hashMap = new HashMap<>();
        h = hashMap;
        hashMap.put(1, new cke());
    }

    public yv7(Activity activity, List<fue> list, y18 y18, FileProcessScene fileProcessScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "paths");
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        this.f12729a = list;
        this.b = y18;
        this.c = fileProcessScene;
        this.d = new WeakReference<>(activity);
    }

    public final void a() {
        this.e.add(1);
    }

    @UiThread
    public final mp1 b() {
        czk czk;
        qje a2;
        Unit unit;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            kg8.H("FileProcessTaskBuilder", 3, a.INSTANCE);
            return null;
        }
        Activity activity = this.d.get();
        if (activity == null) {
            kg8.H("FileProcessTaskBuilder", 3, b.INSTANCE);
            return null;
        }
        if (this.f) {
            czk = new czk(activity);
        } else {
            czk = null;
        }
        Iterator it = arrayList.iterator();
        qje qje = null;
        while (true) {
            qje qje2 = qje;
            while (it.hasNext()) {
                doa doa = h.get(Integer.valueOf(((Number) it.next()).intValue()));
                if (!(doa == null || (a2 = doa.a(activity, this.f12729a, this.b, this.c, czk, this.g)) == null)) {
                    if (qje2 != null) {
                        qje2.d = a2;
                        unit = Unit.INSTANCE;
                        qje2 = a2;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        break;
                    }
                }
            }
            return qje;
            qje = a2;
        }
    }
}
