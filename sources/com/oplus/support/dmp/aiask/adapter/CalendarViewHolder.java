package com.oplus.support.dmp.aiask.adapter;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.icu.text.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.wr4;
import com.oplus.dmp.sdk.aiask.data.CalendarReference;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.R$string;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/CalendarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CalendarViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16033a;
    public final boolean b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarViewHolder(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f16033a = view;
        this.b = z;
        View findViewById = view.findViewById(R$id.ai_ask_item_calendar_result_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.c = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.ai_ask_item_calendar_result_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.d = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.ai_ask_item_calendar_result_desc);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.e = (TextView) findViewById3;
    }

    public final void D(CalendarReference calendarReference) {
        LevelListDrawable levelListDrawable;
        String str;
        boolean z;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(calendarReference, MapController.ITEM_LAYER_TAG);
        Drawable drawable = this.c.getDrawable();
        if (drawable instanceof LevelListDrawable) {
            levelListDrawable = (LevelListDrawable) drawable;
        } else {
            levelListDrawable = null;
        }
        if (levelListDrawable != null) {
            levelListDrawable.setLevel(calendarReference.getType().getValue());
        }
        this.d.setText(calendarReference.getTitle());
        boolean z2 = this.b;
        String str4 = "";
        View view = this.f16033a;
        if (!z2) {
            str = eq.a(view.getContext().getResources().getString(R$string.ai_ask_calendar_name), view.getContext().getResources().getString(R$string.ai_ask_ai_span));
        } else {
            str = str4;
        }
        try {
            if (calendarReference.isRepeat().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str3 = wr4.a(Long.parseLong(calendarReference.getStartTime()));
            } else if (calendarReference.getType() != CalendarReference.CalendarType.TYPE_NORMAL) {
                str3 = view.getContext().getResources().getString(R$string.ai_ask_repeat_schedule);
                Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
            } else {
                String string = view.getContext().getResources().getString(R$string.ai_ask_repeat_schedule);
                long parseLong = Long.parseLong(calendarReference.getStartTime());
                LinkedHashMap linkedHashMap = wr4.f11820a;
                if (parseLong != 0) {
                    try {
                        str2 = DateFormat.getTimeInstance(3).format(Long.valueOf(parseLong));
                        Intrinsics.checkNotNull(str2);
                    } catch (IllegalArgumentException unused) {
                    }
                    str3 = string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str2;
                }
                str2 = str4;
                str3 = string + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str2;
            }
            str4 = str3;
        } catch (NumberFormatException e) {
            Logger.e("MainResultAdapter", lda.b("startTime toLong failed: ", e.getMessage()), new Object[0]);
        }
        this.e.setText(eq.a(str, str4));
    }
}
