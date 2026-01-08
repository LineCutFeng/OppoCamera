package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.recyclerview.widget.RecyclerView;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b6l implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StableColorPageAdapter f2230a;

    public /* synthetic */ b6l(StableColorPageAdapter stableColorPageAdapter) {
        this.f2230a = stableColorPageAdapter;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        StableColorPageAdapter stableColorPageAdapter = this.f2230a;
        Intrinsics.checkNotNullParameter(stableColorPageAdapter, "this$0");
        if (view instanceof DeToolkitCheckedImageView) {
            Object tag = ((DeToolkitCheckedImageView) view).getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) tag).intValue();
            View view2 = null;
            if (stableColorPageAdapter.h == null) {
                PopupWindow popupWindow = new PopupWindow(LayoutInflater.from(view.getContext()).inflate(R$layout.de_toolkit_color_picker_delete_pop, (ViewGroup) null));
                stableColorPageAdapter.h = popupWindow;
                popupWindow.setOutsideTouchable(true);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            PopupWindow popupWindow2 = stableColorPageAdapter.h;
            if (popupWindow2 != null) {
                view2 = popupWindow2.getContentView();
            }
            Intrinsics.checkNotNull(view2);
            view2.measure(makeMeasureSpec, makeMeasureSpec2);
            PopupWindow popupWindow3 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow3);
            PopupWindow popupWindow4 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow4);
            popupWindow3.setWidth(popupWindow4.getContentView().getMeasuredWidth());
            PopupWindow popupWindow5 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow5);
            PopupWindow popupWindow6 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow6);
            popupWindow5.setHeight(popupWindow6.getContentView().getMeasuredHeight());
            PopupWindow popupWindow7 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow7);
            popupWindow7.getContentView().findViewById(R$id.tv_delete).setOnClickListener(new View.OnClickListener(intValue) { // from class: com.oplus.aiunit.vision.c6l
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    Object obj;
                    int size;
                    int i;
                    boolean z;
                    Flow flow;
                    StableColorPageAdapter stableColorPageAdapter2 = StableColorPageAdapter.this;
                    Intrinsics.checkNotNullParameter(stableColorPageAdapter2, "this$0");
                    PopupWindow popupWindow8 = stableColorPageAdapter2.h;
                    Intrinsics.checkNotNull(popupWindow8);
                    popupWindow8.dismiss();
                    List<Integer> list = stableColorPageAdapter2.b;
                    try {
                        Result.Companion companion = Result.Companion;
                        size = list.size();
                        i = this.b;
                        z = false;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (size != 60 || list.get(list.size() - 1).intValue() == 0) {
                        int i2 = i / stableColorPageAdapter2.d;
                        int itemCount = stableColorPageAdapter2.getItemCount();
                        int i3 = stableColorPageAdapter2.d;
                        int i4 = i3 * i2;
                        int i5 = i2 + 1;
                        int min = Math.min(i3 * i5, list.size());
                        int intValue2 = list.remove(i).intValue();
                        int i6 = stableColorPageAdapter2.c;
                        if (i == i6) {
                            stableColorPageAdapter2.c = list.indexOf(Integer.valueOf(intValue2));
                            stableColorPageAdapter2.notifyDataSetChanged();
                        } else {
                            if (i < i6) {
                                stableColorPageAdapter2.c = i6 - 1;
                            }
                            View childAt = stableColorPageAdapter2.f16290a.getChildAt(0);
                            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(i2);
                            Intrinsics.checkNotNull(findViewHolderForAdapterPosition, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter.TheViewHolder");
                            StableColorPageAdapter.TheViewHolder theViewHolder = (StableColorPageAdapter.TheViewHolder) findViewHolderForAdapterPosition;
                            View view4 = theViewHolder.itemView;
                            Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup = (ViewGroup) view4;
                            while (true) {
                                flow = theViewHolder.f16291a;
                                if (i4 >= min) {
                                    break;
                                }
                                View findViewWithTag = viewGroup.findViewWithTag(Integer.valueOf(i4));
                                if (i4 == i) {
                                    viewGroup.removeView(findViewWithTag);
                                    flow.removeView(findViewWithTag);
                                } else if (i4 > i) {
                                    findViewWithTag.setTag(Integer.valueOf(i4 - 1));
                                }
                                i4++;
                            }
                            int i7 = itemCount - 1;
                            if (i2 == i7) {
                                z = true;
                            }
                            if (!z) {
                                LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
                                Intrinsics.checkNotNullExpressionValue(from, "from(parent.context)");
                                int z2 = stableColorPageAdapter2.z(viewGroup, from, min - 1);
                                int[] referencedIds = flow.getReferencedIds();
                                Intrinsics.checkNotNullExpressionValue(referencedIds, "holder.flow.referencedIds");
                                List<Integer> mutableList = ArraysKt.toMutableList(referencedIds);
                                mutableList.add(Integer.valueOf(z2));
                                flow.setReferencedIds(CollectionsKt.toIntArray(mutableList));
                                stableColorPageAdapter2.notifyItemRangeChanged(i5, (itemCount - i2) - 1);
                                if (itemCount != stableColorPageAdapter2.getItemCount()) {
                                    stableColorPageAdapter2.notifyItemRemoved(i7);
                                }
                            }
                            obj = Result.m99constructorimpl(Unit.INSTANCE);
                            if (Result.m102exceptionOrNullimpl(obj) != null) {
                                stableColorPageAdapter2.notifyDataSetChanged();
                            }
                        }
                    } else {
                        int intValue3 = list.remove(i).intValue();
                        if (stableColorPageAdapter2.c == i) {
                            stableColorPageAdapter2.c = list.indexOf(Integer.valueOf(intValue3));
                        }
                        int i8 = stableColorPageAdapter2.c;
                        if (i < i8) {
                            stableColorPageAdapter2.c = i8 - 1;
                        }
                        list.add(0);
                        stableColorPageAdapter2.notifyDataSetChanged();
                    }
                    Function0<Unit> function0 = stableColorPageAdapter2.g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            PopupWindow popupWindow8 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow8);
            PopupWindow popupWindow9 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow9);
            int height = view.getHeight();
            PopupWindow popupWindow10 = stableColorPageAdapter.h;
            Intrinsics.checkNotNull(popupWindow10);
            popupWindow8.showAsDropDown(view, -((popupWindow9.getWidth() - view.getWidth()) / 2), -(popupWindow10.getHeight() + height));
        }
        return true;
    }
}
