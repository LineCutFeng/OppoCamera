package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitHsvPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitRGBPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class q75 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ DeToolkitColorPicker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q75(DeToolkitColorPicker deToolkitColorPicker) {
        super(1);
        this.this$0 = deToolkitColorPicker;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        Object obj;
        StableColorPageAdapter stableColorPageAdapter = this.this$0.v;
        if (stableColorPageAdapter != null && stableColorPageAdapter.A(i)) {
            DeToolkitColorPicker deToolkitColorPicker = this.this$0;
            Integer num = deToolkitColorPicker.d;
            if (num != null) {
                int intValue = num.intValue();
                StableColorPageAdapter stableColorPageAdapter2 = deToolkitColorPicker.v;
                if (stableColorPageAdapter2 != null) {
                    List<Integer> list = stableColorPageAdapter2.b;
                    int size = list.size();
                    ViewPager2 viewPager2 = stableColorPageAdapter2.f16290a;
                    if (size == 60) {
                        Context context = viewPager2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "pager.context");
                        ijm.e(R$string.de_toolkit_stable_color_limit, context);
                        list.remove(list.size() - 1);
                        list.add(Integer.valueOf(intValue));
                        stableColorPageAdapter2.c = list.size() - 1;
                        stableColorPageAdapter2.notifyDataSetChanged();
                    } else {
                        int indexOf = list.indexOf(Integer.valueOf(intValue));
                        list.add(list.size() - 1, Integer.valueOf(intValue));
                        if (indexOf == -1) {
                            stableColorPageAdapter2.c = list.size() - 2;
                        }
                        if (list.size() % stableColorPageAdapter2.d == 1) {
                            stableColorPageAdapter2.notifyDataSetChanged();
                        } else {
                            try {
                                Result.Companion companion = Result.Companion;
                                View childAt = viewPager2.getChildAt(0);
                                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(stableColorPageAdapter2.getItemCount() - 1);
                                Intrinsics.checkNotNull(findViewHolderForAdapterPosition, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter.TheViewHolder");
                                StableColorPageAdapter.TheViewHolder theViewHolder = (StableColorPageAdapter.TheViewHolder) findViewHolderForAdapterPosition;
                                View view = theViewHolder.itemView;
                                Flow flow = theViewHolder.f16291a;
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                                ViewGroup viewGroup = (ViewGroup) view;
                                viewGroup.findViewWithTag(Integer.valueOf(list.size() - 2)).setTag(Integer.valueOf(list.size() - 1));
                                LayoutInflater from = LayoutInflater.from(viewPager2.getContext());
                                Intrinsics.checkNotNullExpressionValue(from, "from(pager.context)");
                                int z = stableColorPageAdapter2.z(viewGroup, from, list.size() - 2);
                                int[] referencedIds = flow.getReferencedIds();
                                Intrinsics.checkNotNullExpressionValue(referencedIds, "holder.flow.referencedIds");
                                List<Integer> mutableList = ArraysKt.toMutableList(referencedIds);
                                mutableList.add(mutableList.size() - 1, Integer.valueOf(z));
                                flow.setReferencedIds(CollectionsKt.toIntArray(mutableList));
                                obj = Result.m99constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                            if (r0 != null) {
                                r0.printStackTrace();
                                stableColorPageAdapter2.notifyDataSetChanged();
                            }
                        }
                    }
                }
                deToolkitColorPicker.i();
            }
            DeToolkitColorPicker.c(this.this$0);
            return;
        }
        DeToolkitColorPicker deToolkitColorPicker2 = this.this$0;
        deToolkitColorPicker2.d = (Integer) deToolkitColorPicker2.getStableColors().get(i);
        DeToolkitColorPicker deToolkitColorPicker3 = this.this$0;
        Integer num2 = deToolkitColorPicker3.d;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            DeToolkitHsvPicker deToolkitHsvPicker = deToolkitColorPicker3.e;
            if (deToolkitHsvPicker != null) {
                deToolkitHsvPicker.setSelectedColor(intValue2);
            }
            DeToolkitRGBPicker deToolkitRGBPicker = deToolkitColorPicker3.h;
            if (deToolkitRGBPicker != null) {
                deToolkitRGBPicker.setSelectedColor(intValue2);
            }
        }
        this.this$0.g();
        this.this$0.h();
        this.this$0.f();
    }
}
