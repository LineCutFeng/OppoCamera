package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterListView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xkf implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12163a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xkf(Object obj, int i) {
        this.f12163a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.f12163a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoCropComponent photoCropComponent = (PhotoCropComponent) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
                Intrinsics.checkNotNullParameter(photoCropComponent, "this$0");
                int action = motionEvent.getAction();
                if (action == 0) {
                    view.setPressed(true);
                    xs7 xs7 = photoCropComponent.g;
                    if (xs7 != null) {
                        xs7.a(true);
                    }
                    view.onTouchEvent(motionEvent);
                } else if (action == 1) {
                    view.setPressed(false);
                    xs7 xs72 = photoCropComponent.g;
                    if (xs72 != null) {
                        xs72.a(false);
                    }
                    view.performClick();
                } else if (action == 3) {
                    view.setPressed(false);
                    xs7 xs73 = photoCropComponent.g;
                    if (xs73 != null) {
                        xs73.a(false);
                    }
                }
                return true;
            default:
                ub6 ub6 = (ub6) obj;
                Intrinsics.checkNotNullParameter(ub6, "this$0");
                AiFilterMenuAdapter aiFilterMenuAdapter = ub6.D;
                AiFilterListView aiFilterListView = null;
                if (aiFilterMenuAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                    aiFilterMenuAdapter = null;
                }
                if (aiFilterMenuAdapter.W()) {
                    if (motionEvent.getAction() == 0) {
                        AiFilterListView aiFilterListView2 = ub6.C;
                        if (aiFilterListView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listView");
                            aiFilterListView2 = null;
                        }
                        if (aiFilterListView2.getManageRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                            return true;
                        }
                        AiFilterListView aiFilterListView3 = ub6.C;
                        if (aiFilterListView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listView");
                        } else {
                            aiFilterListView = aiFilterListView3;
                        }
                        aiFilterListView.setDownOutManageRect(true);
                        return true;
                    } else if (motionEvent.getAction() == 1) {
                        AiFilterListView aiFilterListView4 = ub6.C;
                        if (aiFilterListView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listView");
                            aiFilterListView4 = null;
                        }
                        if (aiFilterListView4.H) {
                            AiFilterListView aiFilterListView5 = ub6.C;
                            if (aiFilterListView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("listView");
                                aiFilterListView5 = null;
                            }
                            if (!aiFilterListView5.getManageRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                AiFilterMenuAdapter aiFilterMenuAdapter2 = ub6.D;
                                if (aiFilterMenuAdapter2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                                    aiFilterMenuAdapter2 = null;
                                }
                                aiFilterMenuAdapter2.X(false);
                            }
                        }
                        AiFilterListView aiFilterListView6 = ub6.C;
                        if (aiFilterListView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listView");
                        } else {
                            aiFilterListView = aiFilterListView6;
                        }
                        aiFilterListView.setDownOutManageRect(false);
                    }
                }
                return view.onTouchEvent(motionEvent);
        }
    }
}
