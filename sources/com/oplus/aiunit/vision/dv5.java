package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DragOptions.kt */
@SourceDebugExtension({"SMAP\nDragOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragOptions.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DragOptions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1549#2:126\n1620#2,3:127\n1549#2:130\n1620#2,3:131\n*S KotlinDebug\n*F\n+ 1 DragOptions.kt\ncom/oplus/gallery/business_lib/util/draganddrop/DragOptions\n*L\n55#1:126\n55#1:127,3\n87#1:130\n87#1:131,3\n*E\n"})
/* loaded from: classes8.dex */
public final class dv5 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3434a = true;

    public static void a(Window window, boolean z, ku5 ku5, int i, MotionEvent motionEvent, v9e v9e) {
        boolean z2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(v9e, "listener");
        if (ku5 != null) {
            if (ku5.f6473a.isEmpty() || ku5.b.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                List<Pair<String, Bitmap>> list = ku5.b;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((Bitmap) ((Pair) it.next()).getSecond());
                }
                blb blb = new blb(window.getContext(), arrayList, ku5.f6473a.size(), i);
                List<String> list2 = zu5.f13140a;
                if (!z) {
                    blb.s = false;
                }
                ClipData clipData = (ClipData) new hue(ku5.f6473a).b;
                Intrinsics.checkNotNullExpressionValue(clipData, "getData(...)");
                View rootView = window.getDecorView().getRootView();
                rootView.setOnDragListener(new wu5(v9e, motionEvent));
                rootView.startDragAndDrop(clipData, blb, null, 769);
                return;
            }
        }
        kg8.o("DragOptions", "startMediaDrag. dragData is null", null);
    }

    public static void b(Window window, ku5 ku5, int i, boolean z) {
        if (window != null && ku5 != null) {
            View rootView = window.getDecorView().getRootView();
            List<Pair<String, Bitmap>> list = ku5.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((Bitmap) ((Pair) it.next()).getSecond());
            }
            blb blb = new blb(window.getContext(), arrayList, ku5.f6473a.size(), i);
            if (!z) {
                blb.s = false;
            }
            rootView.updateDragShadow(blb);
        }
    }
}
