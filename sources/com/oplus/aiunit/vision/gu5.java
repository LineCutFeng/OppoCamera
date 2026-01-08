package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DragAndDropAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nDragAndDropAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/draganddrop/DragAndDropAbilityImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
/* loaded from: classes9.dex */
public final class gu5 extends fl implements v8a {
    public final gu5 b = this;

    @Override // com.oplus.aiunit.vision.v8a
    public final void N7(View view, int i, qpb qpb, f7n f7n, j2g j2g, k2g k2g, l2g l2g) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(f7n, "dragDataAdapter");
        Intrinsics.checkNotNullParameter(j2g, "onStarted");
        Intrinsics.checkNotNullParameter(k2g, "onDrop");
        Intrinsics.checkNotNullParameter(l2g, "onEnded");
        Y0(view, qpb, i, f7n, j2g, k2g, l2g);
    }

    @SuppressLint({"LongParameterList"})
    public final void Y0(View view, View.DragShadowBuilder dragShadowBuilder, int i, lu5 lu5, Function0 function0, Function0 function02, Function1 function1) {
        ClipData clipData;
        View.DragShadowBuilder dragShadowBuilder2;
        ClipData clipData2;
        List<Uri> list;
        List list2;
        String str;
        List b = lu5.b();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (b.isEmpty()) {
            clipData = null;
        } else {
            Object first = CollectionsKt.first((List<? extends Object>) b);
            if (first instanceof fue) {
                if (b instanceof List) {
                    list2 = b;
                } else {
                    list2 = null;
                }
                if (list2 != null) {
                    Intrinsics.checkNotNullParameter(list2, "data");
                    if (list2.isEmpty()) {
                        kg8.e("PathClipDataConvert", "convert, pathList is null or size is 0", null);
                    } else {
                        int size = list2.size();
                        String[] strArr = new String[size];
                        ArrayList arrayList = new ArrayList();
                        Iterator<Integer> it = RangesKt.until(0, size).iterator();
                        while (it.hasNext()) {
                            int nextInt = ((IntIterator) it).nextInt();
                            MediaObject g = j45.g((fue) list2.get(nextInt));
                            if (g != null) {
                                arrayList.add(new ClipData.Item(g.e()));
                                if (g.i()) {
                                    Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                                    str = ((qlc) g).H();
                                } else {
                                    str = "*/*";
                                }
                                strArr[nextInt] = str;
                            }
                        }
                        clipData2 = new ClipData(new ClipDescription("galleryDrag", strArr), (ClipData.Item) arrayList.get(0));
                        for (int i2 = 1; i2 < size; i2++) {
                            clipData2.addItem((ClipData.Item) arrayList.get(i2));
                        }
                        clipData = clipData2;
                    }
                }
                clipData2 = null;
                clipData = clipData2;
            } else {
                if (first instanceof Uri) {
                    if (b instanceof List) {
                        list = b;
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(list, "data");
                        if (list.isEmpty()) {
                            kg8.e("UriClipDataConvert", "convert, pathList is null or size is 0", null);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            for (Uri uri : list) {
                                arrayList3.add(new ClipData.Item(uri));
                                String c = t0d.c(context, uri);
                                if (c == null) {
                                    c = "*/*";
                                }
                                arrayList2.add(c);
                            }
                            ClipData clipData3 = new ClipData(new ClipDescription("galleryDrag", (String[]) arrayList2.toArray(new String[0])), (ClipData.Item) CollectionsKt.first((List<? extends Object>) arrayList3));
                            Iterator<Integer> it2 = RangesKt.until(1, arrayList3.size()).iterator();
                            while (it2.hasNext()) {
                                clipData3.addItem((ClipData.Item) arrayList3.get(((IntIterator) it2).nextInt()));
                            }
                            clipData2 = clipData3;
                            clipData = clipData2;
                        }
                    }
                } else {
                    kg8.o("DragAndDropAbilityImpl", "DragData only support Path or Uri", null);
                }
                clipData2 = null;
                clipData = clipData2;
            }
        }
        List<Bitmap> a2 = lu5.a(b.subList(0, RangesKt.coerceAtMost(((Number) tgc.f(Integer.valueOf(lu5.getCount()), 0, 3)).intValue(), b.size())));
        if (clipData == null || a2.isEmpty()) {
            kg8.K("DragAndDropAbilityImpl", "clipData or draggingPictures is empty.", null);
            return;
        }
        if (dragShadowBuilder == null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNullParameter(a2, "draggingPictures");
            Intrinsics.checkNotNullParameter(lu5, "dragDataAdapter");
            Intrinsics.checkNotNullParameter(context2, "context");
            dragShadowBuilder2 = new blb(context2, a2, lu5.getCount(), i);
        } else {
            dragShadowBuilder2 = dragShadowBuilder;
        }
        view.setOnDragListener(new vu5(function0, function02, function1));
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new fu5(view, clipData, dragShadowBuilder2, this, true, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.v8a
    @WorkerThread
    public final void y3(View view, int i, kue kue, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(kue, "dragDataAdapter");
        Intrinsics.checkNotNullParameter(function0, "onStarted");
        Intrinsics.checkNotNullParameter(function1, "onEnded");
        Y0(view, null, i, kue, function0, eu5.INSTANCE, function1);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
