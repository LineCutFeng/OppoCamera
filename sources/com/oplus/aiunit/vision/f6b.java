package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: IntentExt.kt */
@SourceDebugExtension({"SMAP\nIntentExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentExt.kt\ncom/oplus/gallery/sharepage/IntentExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1#2:59\n1#2:70\n1#2:83\n1603#3,9:60\n1855#3:69\n1856#3:71\n1612#3:72\n1603#3,9:73\n1855#3:82\n1856#3:84\n1612#3:85\n1855#3,2:86\n1855#3,2:88\n*S KotlinDebug\n*F\n+ 1 IntentExt.kt\ncom/oplus/gallery/sharepage/IntentExtKt\n*L\n29#1:70\n32#1:83\n29#1:60,9\n29#1:69\n29#1:71\n29#1:72\n32#1:73,9\n32#1:82\n32#1:84\n32#1:85\n32#1:86,2\n55#1:88,2\n*E\n"})
/* loaded from: classes10.dex */
public final class f6b {
    public static final IntentFilter a(Intent intent) {
        Object obj;
        Uri uri;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Set createSetBuilder = SetsKt.createSetBuilder();
        Uri data = intent.getData();
        if (data != null) {
            Intrinsics.checkNotNull(data);
            createSetBuilder.add(data);
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            obj = extras.get("android.intent.extra.STREAM");
        } else {
            obj = null;
        }
        if (obj instanceof Uri) {
            createSetBuilder.add(obj);
        } else if (obj instanceof ArrayList) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 instanceof Uri) {
                    uri = (Uri) obj2;
                } else {
                    uri = null;
                }
                if (uri != null) {
                    arrayList.add(uri);
                }
            }
            createSetBuilder.addAll(arrayList);
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            IntRange until = RangesKt.until(0, clipData.getItemCount());
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                Uri uri2 = clipData.getItemAt(((IntIterator) it).nextInt()).getUri();
                if (uri2 != null) {
                    arrayList2.add(uri2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                createSetBuilder.add((Uri) it2.next());
            }
        }
        Set<Uri> build = SetsKt.build(createSetBuilder);
        if (intent.getAction() == null && build.isEmpty()) {
            return null;
        }
        IntentFilter intentFilter = new IntentFilter();
        String type = intent.getType();
        if (type != null) {
            try {
                intentFilter.addDataType(type);
            } catch (IntentFilter.MalformedMimeTypeException unused) {
            }
        }
        String action = intent.getAction();
        if (action != null) {
            intentFilter.addAction(action);
        }
        for (Uri uri3 : build) {
            Intrinsics.checkNotNullParameter(intentFilter, "<this>");
            Intrinsics.checkNotNullParameter(uri3, "uri");
            String scheme = uri3.getScheme();
            if (scheme != null) {
                intentFilter.addDataScheme(scheme);
            }
            String host = uri3.getHost();
            if (host != null) {
                intentFilter.addDataAuthority(host, null);
            }
            String path = uri3.getPath();
            if (path != null) {
                intentFilter.addDataPath(path, 0);
            }
        }
        return intentFilter;
    }
}
