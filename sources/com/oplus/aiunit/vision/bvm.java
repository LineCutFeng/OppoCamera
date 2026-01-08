package com.oplus.aiunit.vision;

import android.app.SharedElementCallback;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TransitionElementCallback.kt */
/* loaded from: classes10.dex */
public final class bvm extends SharedElementCallback {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f2547a;
    public final TextView b;
    public final ViewGroup c;
    public float d;
    public ColorStateList e;

    /* compiled from: TransitionElementCallback.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Map<String, View> $sharedElements;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, View> map) {
            super(0);
            this.$sharedElements = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "mapSharedElement sharedElements:" + this.$sharedElements;
        }
    }

    public bvm(Intent intent, TextView textView, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.f2547a = intent;
        this.b = textView;
        this.c = viewGroup;
    }

    @Override // android.app.SharedElementCallback
    public final void onMapSharedElements(List<String> list, Map<String, View> map) {
        Intrinsics.checkNotNullParameter(list, "names");
        Intrinsics.checkNotNullParameter(map, "sharedElements");
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (!(StringsKt__StringsJVMKt.startsWith$default(str, "android", false, 2, null))) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                map.remove((String) it.next());
            }
        }
        TextView textView = this.b;
        String transitionName = textView.getTransitionName();
        Intrinsics.checkNotNull(transitionName);
        list.add(transitionName);
        map.put(transitionName, textView);
        ViewGroup viewGroup = this.c;
        String transitionName2 = viewGroup.getTransitionName();
        Intrinsics.checkNotNull(transitionName2);
        list.add(transitionName2);
        map.put(transitionName2, viewGroup);
        kg8.i("TransitionElementCallback", new a(map), 2);
    }

    @Override // android.app.SharedElementCallback
    public final void onSharedElementEnd(List<String> list, List<? extends View> list2, List<? extends View> list3) {
        Intrinsics.checkNotNullParameter(list, "sharedElementNames");
        Intrinsics.checkNotNullParameter(list2, "sharedElements");
        Intrinsics.checkNotNullParameter(list3, "sharedElementSnapshots");
        float f = this.d;
        TextView textView = this.b;
        textView.setTextSize(0, f);
        ColorStateList colorStateList = this.e;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Override // android.app.SharedElementCallback
    public final void onSharedElementStart(List<String> list, List<? extends View> list2, List<? extends View> list3) {
        Intrinsics.checkNotNullParameter(list, "sharedElementNames");
        Intrinsics.checkNotNullParameter(list2, "sharedElements");
        Intrinsics.checkNotNullParameter(list3, "sharedElementSnapshots");
        TextView textView = this.b;
        this.d = textView.getTextSize();
        this.e = textView.getTextColors();
        Bundle extras = this.f2547a.getExtras();
        if (extras == null) {
            kg8.K("TransitionElementCallback", "onSharedElementStart, intent is null", null);
        } else {
            textView.setTextSize(0, extras.getFloat(TtmlNode.ATTR_TTS_FONT_SIZE, this.d));
        }
    }
}
