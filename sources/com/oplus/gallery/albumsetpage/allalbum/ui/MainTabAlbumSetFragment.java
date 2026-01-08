package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.a92;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.b4d;
import com.oplus.aiunit.vision.bda;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c9e;
import com.oplus.aiunit.vision.di0;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e4c;
import com.oplus.aiunit.vision.ej0;
import com.oplus.aiunit.vision.ejd;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.f4c;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.g4c;
import com.oplus.aiunit.vision.gjh;
import com.oplus.aiunit.vision.h4c;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i4c;
import com.oplus.aiunit.vision.ikk;
import com.oplus.aiunit.vision.ilc;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.jkk;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.k3a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kxc;
import com.oplus.aiunit.vision.lxc;
import com.oplus.aiunit.vision.mxc;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.nda;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.o4c;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.qmb;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.r38;
import com.oplus.aiunit.vision.s58;
import com.oplus.aiunit.vision.si0;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.thj;
import com.oplus.aiunit.vision.ti0;
import com.oplus.aiunit.vision.u82;
import com.oplus.aiunit.vision.ui0;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.v3c;
import com.oplus.aiunit.vision.w4c;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.x5h;
import com.oplus.aiunit.vision.xfd;
import com.oplus.aiunit.vision.xna;
import com.oplus.aiunit.vision.y3c;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y82;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.ys2;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.z3c;
import com.oplus.aiunit.vision.z82;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.aiunit.vision.zwc;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumItemView;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.uikit.toolbar.OverflowMenuItem;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.basebiz.widget.BackgroundBlurView;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import com.oplus.gallery.basebiz.widget.MultiLayerImageView;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.util.draganddrop.DropAlbumSetManager;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MainTabAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/xna;", "Lcom/oplus/aiunit/vision/nda;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainTabAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BlurButtonWrapperView.kt\ncom/oplus/gallery/basebiz/widget/BlurButtonWrapperView\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1351:1\n1#2:1352\n77#3,3:1353\n77#3,3:1360\n1549#4:1356\n1620#4,3:1357\n162#5,8:1363\n*S KotlinDebug\n*F\n+ 1 MainTabAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment\n*L\n832#1:1353,3\n972#1:1360,3\n852#1:1356\n852#1:1357,3\n1064#1:1363,8\n*E\n"})
/* loaded from: classes8.dex */
public final class MainTabAlbumSetFragment extends TemplateFragment implements com.oplus.gallery.basebiz.sidepane.a, xna, nda {
    public static final /* synthetic */ int I0 = 0;
    public boolean A0;
    public final d B0;
    public final Lazy C0;
    public final Lazy D0;
    public COUIPopupListWindow E0;
    public final Lazy F0;
    public final Lazy G0;
    public final Lazy H0;
    public int e0;
    public RecyclerView f0;
    public MainTabAlbumSetViewModel g0;
    public jkk h0;
    public xfd i0;
    public b4d j0;
    public ilc k0;
    public x5h l0;
    public MultiTypeListAdapter<uln, BaseViewHolder<uln>> n0;
    public AlbumViewData q0;
    public final ActivityResultLauncher<Intent> r0;
    public DynamicMapCover t0;
    public k3a x0;
    public dj0 y0;
    public final Lazy z0;
    public final String d0 = "MainTabAlbumSetFragment";
    public final Lazy m0 = LazyKt.lazy(new f(this));
    public final String o0 = "main_tab_album_set_fragment";
    public boolean p0 = true;
    public final Lazy s0 = LazyKt.lazy(new c(this));
    public boolean u0 = true;
    public boolean v0 = true;
    public final z3c w0 = new z3c(this, 0);

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (BlurButtonWrapperView) activity.findViewById(R$id.album_add_wrapper_view);
            }
            return null;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* compiled from: MainTabAlbumSetFragment.kt */
        @SourceDebugExtension({"SMAP\nMainTabAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment$albumClickListener$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1351:1\n1#2:1352\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a implements c9e<AlbumViewData> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MainTabAlbumSetFragment f13317a;

            public a(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
                this.f13317a = mainTabAlbumSetFragment;
            }

            /* JADX WARNING: Removed duplicated region for block: B:115:0x01f2  */
            /* JADX WARNING: Removed duplicated region for block: B:118:0x0207  */
            /* JADX WARNING: Removed duplicated region for block: B:56:0x0138  */
            /* JADX WARNING: Removed duplicated region for block: B:57:0x013c  */
            @Override // com.oplus.aiunit.vision.cbb
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void o(int r20, int r21, android.view.View r22, com.oplus.aiunit.vision.uln r23) {
                /*
                // Method dump skipped, instructions count: 544
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment.b.a.o(int, int, android.view.View, com.oplus.aiunit.vision.uln):void");
            }

            @Override // com.oplus.aiunit.vision.c9e
            public final boolean p0(int i, int i2, View view, uln uln) {
                boolean z;
                boolean z2;
                boolean z3;
                FragmentActivity activity;
                ViewGroup viewGroup;
                gjh gjh;
                float f;
                int i3;
                boolean z4;
                boolean z5;
                boolean z6;
                MainTabAlbumSetFragment mainTabAlbumSetFragment;
                Unit unit;
                Bundle bundle;
                Activity activity2;
                boolean z7;
                Bitmap bitmap;
                int i4;
                float f2;
                ImageView imageView;
                int i5;
                boolean z8;
                PopupMenuConfigRule popupMenuConfigRule;
                boolean z9;
                COUIPopupListWindow cOUIPopupListWindow;
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                boolean z15;
                boolean z16;
                boolean z17;
                boolean z18;
                boolean z19;
                boolean z20;
                boolean z21;
                boolean z22;
                float f3;
                Resources resources;
                boolean z23;
                AlbumViewData albumViewData = (AlbumViewData) uln;
                Intrinsics.checkNotNullParameter(view, "view");
                kg8.c("MainTabAlbumSetFragment", 3, new b(i, albumViewData));
                if (albumViewData == null) {
                    return false;
                }
                MainTabAlbumSetFragment mainTabAlbumSetFragment2 = this.f13317a;
                if (yt4.b(mainTabAlbumSetFragment2.getContext())) {
                    kg8.c("MainTabAlbumSetFragment", 3, c.INSTANCE);
                    return false;
                }
                int i6 = ti0.h;
                int albumId = albumViewData.getAlbumId();
                if (albumId == pr4.a() || albumId == pr4.c()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && albumId != pr4.b()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 || (activity = mainTabAlbumSetFragment2.getActivity()) == null || (viewGroup = (ViewGroup) activity.findViewById(R$id.base_fragment_container)) == null) {
                    z3 = true;
                } else {
                    int intValue = mainTabAlbumSetFragment2.k().f14055a.f14056a.intValue() - mainTabAlbumSetFragment2.S2();
                    if (view instanceof gjh) {
                        gjh = (gjh) view;
                    } else {
                        gjh = null;
                    }
                    if (gjh != null) {
                        gjh.setPopupMenuRuleEnabled(true);
                    }
                    if (gjh != null) {
                        gjh.setOffsetX(intValue);
                    }
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (view instanceof MediaAlbumItemView) {
                        MediaAlbumItemView mediaAlbumItemView = (MediaAlbumItemView) view;
                        View view2 = mediaAlbumItemView.f;
                        if (view2 == null || view2.getVisibility() != 0) {
                            z23 = false;
                        } else {
                            z23 = true;
                        }
                        if (z23) {
                            booleanRef.element = true;
                            mediaAlbumItemView.setItemDividerVisibility(false);
                        }
                    }
                    Context context = mainTabAlbumSetFragment2.getContext();
                    if (context == null || (resources = context.getResources()) == null) {
                        f = 0.0f;
                    } else {
                        f = resources.getDimension(R$dimen.album_group_panel_card_view_radius);
                    }
                    int attrColor = COUIContextUtil.getAttrColor(mainTabAlbumSetFragment2.getContext(), R$attr.gColorCardBackground);
                    if (COUIDarkModeUtil.isNightMode(mainTabAlbumSetFragment2.getContext())) {
                        i3 = COUIContextUtil.getColor(mainTabAlbumSetFragment2.getContext(), R$color.coui_color_background_with_card_dark);
                    } else {
                        i3 = 0;
                    }
                    r38 r38 = new r38(attrColor, i3);
                    if (albumViewData instanceof MediaAlbumViewData) {
                        r38.c = false;
                        int positionInGroup = ((MediaAlbumViewData) albumViewData).getPositionInGroup();
                        if (positionInGroup == 1) {
                            r38.d = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
                        } else if (positionInGroup == 2) {
                            r38.d = null;
                        } else if (positionInGroup != 3) {
                            r38.d = new float[]{f, f, f, f, f, f, f, f};
                        } else {
                            r38.d = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
                        }
                    } else {
                        Context context2 = mainTabAlbumSetFragment2.getContext();
                        if (context2 != null) {
                            f3 = mainTabAlbumSetFragment2.y0.c(context2);
                        } else {
                            f3 = 0.0f;
                        }
                        r38.d = new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
                    }
                    ti0 ti0 = (ti0) mainTabAlbumSetFragment2.s0.getValue();
                    d dVar = new d(booleanRef, view, mainTabAlbumSetFragment2, gjh);
                    ti0.getClass();
                    Intrinsics.checkNotNullParameter(view, "anchorView");
                    Intrinsics.checkNotNullParameter(viewGroup, "containerView");
                    Intrinsics.checkNotNullParameter(r38, "floatingViewParams");
                    Intrinsics.checkNotNullParameter(dVar, "popupWindowDismissListener");
                    ArrayList<zwc> arrayList = new ArrayList();
                    fma fma = ti0.b;
                    if (fma == null || !hma.k(fma)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    int albumId2 = albumViewData.getAlbumId();
                    if (albumId2 == pr4.a() || albumId2 == pr4.c()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5 && albumId2 != pr4.b()) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (!z6) {
                        if (albumId2 == pr4.v()) {
                            arrayList.add(ti0.a(albumViewData));
                            arrayList.add(ti0.b(albumViewData));
                        } else {
                            if (albumId2 == pr4.k() || albumId2 == pr4.o()) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10 && albumId2 != pr4.h()) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (!z11 && albumId2 != pr4.l()) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (!z12 && albumId2 != pr4.q()) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (!z13 && albumId2 != pr4.r()) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (!z14 && albumId2 != pr4.g()) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z15 && albumId2 != pr4.x()) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (!z16 && albumId2 != pr4.m()) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (!z17 && albumId2 != pr4.j()) {
                                z18 = false;
                            } else {
                                z18 = true;
                            }
                            if (!z18 && albumId2 != pr4.p()) {
                                z19 = false;
                            } else {
                                z19 = true;
                            }
                            if (!z19 && albumId2 != pr4.u()) {
                                z20 = false;
                            } else {
                                z20 = true;
                            }
                            if (!z20 && albumId2 != pr4.f()) {
                                z21 = false;
                            } else {
                                z21 = true;
                            }
                            if (!z21 && albumId2 != pr4.s()) {
                                z22 = false;
                            } else {
                                z22 = true;
                            }
                            if (z22) {
                                arrayList.add(ti0.b(albumViewData));
                            } else if (albumId2 == pr4.n()) {
                                arrayList.add(ti0.b(albumViewData));
                                if (z4) {
                                    arrayList.add(ti0.c(albumViewData));
                                }
                            } else if (albumId2 == pr4.e()) {
                                arrayList.add(ti0.a(albumViewData));
                                if (ti0.d()) {
                                    arrayList.add(ti0.i.getValue());
                                }
                                if (!ys2.j()) {
                                    arrayList.add(ti0.j.getValue());
                                }
                                arrayList.add(ti0.b(albumViewData));
                                if (z4) {
                                    arrayList.add(ti0.c(albumViewData));
                                }
                                arrayList.add(ti0.l.getValue());
                            } else if (albumId2 == pr4.i()) {
                                if (ti0.d()) {
                                    arrayList.add(ti0.i.getValue());
                                }
                                arrayList.add(ti0.b(albumViewData));
                                if (z4) {
                                    arrayList.add(ti0.c(albumViewData));
                                }
                                arrayList.add(ti0.l.getValue());
                            } else if (albumId2 == pr4.t()) {
                                if (ti0.d()) {
                                    arrayList.add(ti0.i.getValue());
                                }
                                arrayList.add(ti0.j.getValue());
                                arrayList.add(ti0.b(albumViewData));
                                if (z4) {
                                    arrayList.add(ti0.c(albumViewData));
                                }
                                arrayList.add(ti0.l.getValue());
                            } else {
                                arrayList.add(ti0.a(albumViewData));
                                if (ti0.d()) {
                                    arrayList.add(ti0.i.getValue());
                                }
                                arrayList.add(ti0.j.getValue());
                                arrayList.add(ti0.b(albumViewData));
                                if (z4) {
                                    arrayList.add(ti0.c(albumViewData));
                                }
                                arrayList.add(ti0.l.getValue());
                            }
                        }
                    }
                    if (!(!arrayList.isEmpty())) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        Lazy lazy = ti0.e;
                        di0 di0 = (di0) lazy.getValue();
                        if (!Intrinsics.areEqual(albumViewData, di0.d)) {
                            di0.d = albumViewData;
                        }
                        ej0 f4 = di0.f();
                        AlbumViewData albumViewData2 = di0.d;
                        if (albumViewData2 != null) {
                            f4.b = albumViewData2;
                        } else {
                            f4.getClass();
                        }
                        di0 di02 = (di0) lazy.getValue();
                        Object tag = view.getTag(ti0.h);
                        if (tag instanceof Bundle) {
                            bundle = (Bundle) tag;
                        } else {
                            bundle = null;
                        }
                        di02.g = bundle;
                        Lazy lazy2 = ti0.c;
                        mxc mxc = (mxc) lazy2.getValue();
                        di0 di03 = (di0) lazy.getValue();
                        mxc.getClass();
                        Intrinsics.checkNotNullParameter(view, "anchorView");
                        Intrinsics.checkNotNullParameter(arrayList, "menuList");
                        if (arrayList.isEmpty()) {
                            kg8.c("MenuPopupWindow", 3, lxc.INSTANCE);
                            mainTabAlbumSetFragment = mainTabAlbumSetFragment2;
                            activity2 = null;
                        } else {
                            ArrayList arrayList2 = new ArrayList(arrayList.size());
                            PopupListItem.Builder builder = new PopupListItem.Builder();
                            for (zwc zwc : arrayList) {
                                builder.setTitle(view.getContext().getResources().getString(zwc.f13168a)).setIsEnable(true).setSubMenuItemList(null);
                                builder.setIsChecked(zwc.c);
                                builder.setTitleColorList(ColorStateList.valueOf(view.getContext().getColor(zwc.b)));
                                arrayList2.add(builder.build());
                                mainTabAlbumSetFragment2 = mainTabAlbumSetFragment2;
                            }
                            mainTabAlbumSetFragment = mainTabAlbumSetFragment2;
                            activity2 = null;
                            COUIPopupListWindow cOUIPopupListWindow2 = mxc.f7367a;
                            if (cOUIPopupListWindow2 != null) {
                                z8 = cOUIPopupListWindow2.isShowing();
                            } else {
                                z8 = false;
                            }
                            if (z8 && (cOUIPopupListWindow = mxc.f7367a) != null) {
                                cOUIPopupListWindow.dismiss();
                            }
                            if (mxc.f7367a == null) {
                                COUIPopupListWindow cOUIPopupListWindow3 = new COUIPopupListWindow(view.getContext());
                                cOUIPopupListWindow3.setDismissTouchOutside(true);
                                cOUIPopupListWindow3.setUseBackgroundBlur(false);
                                mxc.f7367a = cOUIPopupListWindow3;
                            }
                            COUIPopupListWindow cOUIPopupListWindow4 = mxc.f7367a;
                            if (cOUIPopupListWindow4 != null) {
                                cOUIPopupListWindow4.setOnItemClickListener(new kxc(di03, arrayList, mxc));
                                cOUIPopupListWindow4.setItemList(arrayList2);
                                cOUIPopupListWindow4.dismiss();
                                if (view instanceof PopupMenuConfigRule) {
                                    popupMenuConfigRule = (PopupMenuConfigRule) view;
                                } else {
                                    popupMenuConfigRule = null;
                                }
                                if (popupMenuConfigRule != null) {
                                    if (popupMenuConfigRule.getBarrierDirection() == 0) {
                                        z9 = false;
                                        cOUIPopupListWindow4.setGlobalOffset(ResourceUtils.a(view.getContext(), -50.0f), 0);
                                    } else {
                                        z9 = false;
                                        cOUIPopupListWindow4.setGlobalOffset(ResourceUtils.a(view.getContext(), 50.0f), 0);
                                    }
                                    cOUIPopupListWindow4.setNonApplicationType(z9, z9);
                                }
                                cOUIPopupListWindow4.show(view);
                            }
                        }
                        mxc mxc2 = (mxc) lazy2.getValue();
                        si0 si0 = new si0(dVar, ti0);
                        mxc2.getClass();
                        Intrinsics.checkNotNullParameter(si0, "onDismissListener");
                        COUIPopupListWindow cOUIPopupListWindow5 = mxc2.f7367a;
                        if (cOUIPopupListWindow5 != null) {
                            cOUIPopupListWindow5.setOnDismissListener(si0);
                        }
                        a92 a92 = new a92(view, viewGroup, r38);
                        ti0.f = a92;
                        View view3 = a92.f1832a;
                        boolean z24 = view3 instanceof ViewGroup;
                        r38 r382 = a92.c;
                        if (z24) {
                            z7 = false;
                            bitmap = zln.f(view3, r382.f9260a, r382.b, false, 4);
                        } else {
                            z7 = false;
                            view3.setDrawingCacheEnabled(true);
                            bitmap = Bitmap.createBitmap(view3.getDrawingCache());
                            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                            view3.setDrawingCacheEnabled(false);
                        }
                        Context context3 = a92.d;
                        ImageView imageView2 = new ImageView(context3);
                        COUIDarkModeUtil.setForceDarkAllow(imageView2, z7);
                        float[] fArr = r382.d;
                        if (fArr != null) {
                            imageView2.setOutlineProvider(new u82(fArr));
                            imageView2.setClipToOutline(true);
                        }
                        imageView2.setImageBitmap(bitmap);
                        int width = view3.getWidth();
                        int height = view3.getHeight();
                        RectF rectF = new RectF(0.0f, 0.0f, (float) view3.getWidth(), (float) view3.getHeight());
                        Matrix matrix = view3.getMatrix();
                        if (!matrix.isIdentity()) {
                            Matrix matrix2 = new Matrix();
                            matrix.invert(matrix2);
                            matrix2.mapRect(rectF);
                        }
                        int[] iArr = new int[2];
                        view3.getLocationInWindow(iArr);
                        boolean e = ResourceUtils.e(context3);
                        if (e) {
                            if (context3 instanceof Activity) {
                                activity2 = (Activity) context3;
                            }
                            if (activity2 != null) {
                                i5 = ogj.f(activity2).x;
                            } else {
                                i5 = context3.getResources().getDisplayMetrics().widthPixels;
                                kg8.c("BlurViewHelper", 3, new z82(i5));
                            }
                            i4 = ((i5 - iArr[0]) - view3.getWidth()) - ((int) rectF.left);
                        } else {
                            i4 = iArr[0] + ((int) rectF.left);
                        }
                        int i7 = i4 - intValue;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
                        if (e) {
                            layoutParams.rightMargin = i7;
                        } else {
                            layoutParams.leftMargin = i7;
                        }
                        z3 = true;
                        layoutParams.topMargin = iArr[1] + ((int) rectF.top);
                        imageView2.setLayoutParams(layoutParams);
                        a92.f = imageView2;
                        ViewGroup viewGroup2 = a92.b;
                        BackgroundBlurView backgroundBlurView = a92.e;
                        viewGroup2.addView(backgroundBlurView);
                        viewGroup2.addView(a92.f);
                        view3.setVisibility(4);
                        if (r382.c && (imageView = a92.f) != null) {
                            COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
                            cOUISpringForce.setBounce(0.2f);
                            cOUISpringForce.setResponse(0.4f);
                            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(imageView, DynamicAnimation.SCALE_X);
                            cOUISpringAnimation.setStartValue(0.93f);
                            cOUISpringAnimation.setSpring(cOUISpringForce);
                            f2 = 0.0f;
                            cOUISpringAnimation.setStartVelocity(0.0f);
                            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(imageView, DynamicAnimation.SCALE_Y);
                            cOUISpringAnimation2.setStartValue(0.93f);
                            cOUISpringAnimation2.setSpring(cOUISpringForce);
                            cOUISpringAnimation2.setStartVelocity(0.0f);
                            cOUISpringAnimation.start();
                            cOUISpringAnimation2.start();
                        } else {
                            f2 = 0.0f;
                        }
                        if (nj1.b()) {
                            a92.a(f2, 80.0f, new y82(a92));
                        } else {
                            backgroundBlurView.setBackgroundColor(context3.getColor(com.oplus.gallery.albumsetpage.R$color.blur_view_background_color));
                            a92.b(f2, 1.0f);
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        mainTabAlbumSetFragment = mainTabAlbumSetFragment2;
                        z3 = true;
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.c("AlbumSetMenuManager", 3, new ui0(albumViewData));
                    }
                    MainTabAlbumSetFragment.C3(mainTabAlbumSetFragment, false);
                }
                return z3;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ti0> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ti0 invoke() {
            CoroutineScope coroutineScope;
            FragmentActivity activity = this.this$0.getActivity();
            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.this$0.g0;
            if (mainTabAlbumSetViewModel == null || (coroutineScope = ViewModelKt.getViewModelScope(mainTabAlbumSetViewModel)) == null) {
                coroutineScope = y41.f12395a;
            }
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            ti0 ti0 = new ti0(new qmb(baseActivity, coroutineScope, lifecycle));
            ti0.b = this.this$0.Z2();
            return ti0;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d implements OnCloudSwitchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ MainTabAlbumSetFragment f13318a;

        public d(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            this.f13318a = mainTabAlbumSetFragment;
        }

        @Override // com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener
        public final void a(OnCloudSwitchListener.SwitchType switchType, boolean z) {
            Intrinsics.checkNotNullParameter(switchType, "switchType");
            if (OnCloudSwitchListener.SwitchType.SHARED_ALBUM == switchType) {
                this.f13318a.A0 = z;
            }
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends n58 {
        public final /* synthetic */ MainTabAlbumSetFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(mainTabAlbumSetFragment);
            this.b = mainTabAlbumSetFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.b;
            if (z) {
                mainTabAlbumSetFragment.q(mainTabAlbumSetFragment.h3());
                hma.d(mainTabAlbumSetFragment.Z2(), mainTabAlbumSetFragment.getContext(), mainTabAlbumSetFragment.u());
            }
            Insets d = qol.d(windowInsetsCompat, true);
            int i3 = MainTabAlbumSetFragment.I0;
            int F3 = mainTabAlbumSetFragment.F3(com.oplus.gallery.basebiz.R$dimen.common_bottom_navigation_menu_height);
            if (mainTabAlbumSetFragment.d3()) {
                i = F3 + d.bottom;
            } else if (mainTabAlbumSetFragment.e3()) {
                i = F3 + mainTabAlbumSetFragment.F3(com.oplus.gallery.basebiz.R$dimen.main_tab_bottom_bar_margin_bottom_extra);
            } else {
                i = d.bottom;
            }
            int F32 = mainTabAlbumSetFragment.F3(com.oplus.gallery.basebiz.R$dimen.main_album_fragment_recycler_view_padding_bottom);
            if (mainTabAlbumSetFragment.W()) {
                i2 = mainTabAlbumSetFragment.F3(com.oplus.gallery.basebiz.R$dimen.main_album_fragment_recycler_view_padding_bottom_extra);
            } else {
                i2 = 0;
            }
            int B = mainTabAlbumSetFragment.B(true) + mainTabAlbumSetFragment.F3(com.support.toolbar.R$dimen.toolbar_min_height);
            RecyclerView recyclerView = mainTabAlbumSetFragment.f0;
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), B, recyclerView.getPaddingRight(), i + F32 + i2);
            }
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<jlb> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jlb invoke() {
            Resources resources;
            jlb jlb = new jlb();
            MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
            RectF rectF = jlb.g;
            Context context = mainTabAlbumSetFragment.getContext();
            rectF.top = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimension(com.oplus.gallery.basebiz.R$dimen.main_tab_album_set_fragment_item_view_top_gap);
            return jlb;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<bda> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final bda invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            if (parentFragment instanceof bda) {
                return (bda) parentFragment;
            }
            return null;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<MainTabToolbar> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MainTabToolbar invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            bda bda = parentFragment instanceof bda ? (bda) parentFragment : null;
            if (bda != null) {
                return bda.K0();
            }
            return null;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    @SourceDebugExtension({"SMAP\nMainTabAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment$newCreateAlbumMenu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1351:1\n1#2:1352\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<ejd> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ejd invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return new ejd(activity);
            }
            return null;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $uiConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(AppUiResponder.b bVar) {
            super(0);
            this.$uiConfig = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAppUiStateChanged,windowWidth:" + this.$uiConfig.f14055a + " windowHeight:" + this.$uiConfig.b;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$onDestroy$1", f = "MainTabAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MainTabAlbumSetFragment mainTabAlbumSetFragment, Continuation<? super k> continuation) {
            super(2, continuation);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e01.c().E(this.this$0.B0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMenuFastDoubleClick. ignore and return.";
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMenuClick] Invalid view id!";
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<BlurButtonWrapperView> {
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BlurButtonWrapperView invoke() {
            MainTabToolbar mainTabToolbar = (MainTabToolbar) this.this$0.F0.getValue();
            if (mainTabToolbar != null) {
                return mainTabToolbar.getOverflowButtonWrapperView();
            }
            return null;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ ActivityResult $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ActivityResult activityResult) {
            super(0);
            this.$it = activityResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resultLauncher privacy password result " + this.$it.getResultCode();
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ String $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str) {
            super(0);
            this.$it = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateSafeBox: configId=" + this.$it;
        }
    }

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13321a;

        public q(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13321a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13321a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13321a;
        }

        public final int hashCode() {
            return this.f13321a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13321a.invoke(obj);
        }
    }

    public MainTabAlbumSetFragment() {
        dj0 dj0;
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new y3c(this, 0));
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.r0 = registerForActivityResult;
        int S2 = S2();
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.y0 = dj0;
        this.z0 = LazyKt.lazy(new b(this));
        this.B0 = new d(this);
        this.C0 = LazyKt.lazy(new a(this));
        this.D0 = LazyKt.lazy(new i(this));
        this.F0 = LazyKt.lazy(new h(this));
        this.G0 = LazyKt.lazy(new n(this));
        this.H0 = LazyKt.lazy(new g(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004c, code lost:
        if (r4 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006b, code lost:
        if (r0 == false) goto L_0x006d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void B3(com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment r8) {
        /*
            com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter<com.oplus.aiunit.vision.uln, com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder<com.oplus.aiunit.vision.uln>> r0 = r8.n0
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r0 = r0.f
            goto L_0x0009
        L_0x0008:
            r0 = r1
        L_0x0009:
            r2 = 1
            if (r0 <= r2) goto L_0x000e
            goto L_0x006d
        L_0x000e:
            if (r0 != r2) goto L_0x004f
            com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel r3 = r8.g0
            r4 = 0
            if (r3 == 0) goto L_0x004c
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel$a> r3 = r3.f
            java.lang.Object r3 = r3.getValue()
            com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel$a r3 = (com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel.a) r3
            if (r3 == 0) goto L_0x004c
            java.util.List<com.oplus.aiunit.vision.uln> r3 = r3.b
            if (r3 == 0) goto L_0x004c
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0029:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x004a
            java.lang.Object r5 = r3.next()
            r6 = r5
            com.oplus.aiunit.vision.uln r6 = (com.oplus.aiunit.vision.uln) r6
            if (r6 == 0) goto L_0x003d
            java.lang.String r6 = r6.getId()
            goto L_0x003e
        L_0x003d:
            r6 = r4
        L_0x003e:
            r7 = 4
            java.lang.String r7 = java.lang.String.valueOf(r7)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L_0x0029
            r4 = r5
        L_0x004a:
            com.oplus.aiunit.vision.uln r4 = (com.oplus.aiunit.vision.uln) r4
        L_0x004c:
            if (r4 != 0) goto L_0x004f
            goto L_0x006d
        L_0x004f:
            if (r0 != r2) goto L_0x006e
            com.oplus.aiunit.vision.b4d r0 = r8.j0
            if (r0 == 0) goto L_0x006a
            androidx.lifecycle.MediatorLiveData r0 = r0.s
            if (r0 == 0) goto L_0x006a
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x0062
            goto L_0x006a
        L_0x0062:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x006a
            r0 = r2
            goto L_0x006b
        L_0x006a:
            r0 = r1
        L_0x006b:
            if (r0 != 0) goto L_0x006e
        L_0x006d:
            r2 = r1
        L_0x006e:
            if (r2 == 0) goto L_0x0074
            r8.y3(r1)
            goto L_0x0077
        L_0x0074:
            r8.c3()
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment.B3(com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment):void");
    }

    public static final void C3(MainTabAlbumSetFragment mainTabAlbumSetFragment, boolean z) {
        ViewPager2 viewPager2;
        mainTabAlbumSetFragment.u0 = z;
        xfd xfd = mainTabAlbumSetFragment.i0;
        if (xfd != null) {
            xfd.r = z;
        }
        FragmentActivity activity = mainTabAlbumSetFragment.getActivity();
        if (activity != null) {
            viewPager2 = (ViewPager2) activity.findViewById(com.oplus.gallery.albumsetpage.R$id.view_pager);
        } else {
            viewPager2 = null;
        }
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(z);
        }
    }

    public static void D3(AlbumViewData albumViewData) {
        String str;
        String str2;
        String id = albumViewData.getId();
        String title = albumViewData.getTitle();
        if (!((List) dm0.e.getValue()).contains(Integer.valueOf(albumViewData.getAlbumId()))) {
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            boolean z = false;
            if (supportedAbilities != null) {
                z = supportedAbilities.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, false);
            }
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            String str3 = "";
            if (supportedAbilities2 != null) {
                str2 = supportedAbilities2.getString("bucketPath", str3);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                str3 = str2;
            }
            if (z) {
                str = "user_created_album";
            } else if (!(!StringsKt.isBlank(str3)) || StringsKt.startsWith(str3, oj5.e.c(), true)) {
                str = "system_album";
            } else {
                str = "non_system_app_album";
            }
        } else if (albumViewData.getAlbumId() == pr4.s()) {
            str = "recycle_album";
        } else {
            str = "media_album";
        }
        fn0.d(null, id, title, str);
        fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
    }

    public static /* synthetic */ void H3(MainTabAlbumSetFragment mainTabAlbumSetFragment, AlbumViewData albumViewData, int i2, View view, float f2, int i3) {
        int i4;
        boolean z = false;
        if ((i3 & 2) != 0) {
            i4 = 0;
        } else {
            i4 = i2;
        }
        if ((i3 & 4) != 0) {
            view = null;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        if ((i3 & 16) != 0) {
            f2 = 0.0f;
        }
        mainTabAlbumSetFragment.G3(albumViewData, i4, view, z, f2);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        dj0 dj0;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        int S2 = S2();
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.y0 = dj0;
        jkk jkk = this.h0;
        if (jkk != null) {
            jkk.A0(sidePaneState);
        }
        xfd xfd = this.i0;
        if (xfd != null) {
            xfd.i(false);
        }
        x5h x5h = this.l0;
        if (x5h != null) {
            x5h.j();
        }
        ilc ilc = this.k0;
        if (ilc != null) {
            ilc.A0(sidePaneState);
        }
        b4d b4d = this.j0;
        if (b4d != null) {
            b4d.A0(sidePaneState);
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void D() {
        BlurButtonWrapperView blurButtonWrapperView;
        MultiLayerImageView multiLayerImageView;
        Context context = getContext();
        if (context != null && (blurButtonWrapperView = (BlurButtonWrapperView) this.G0.getValue()) != null) {
            if (blurButtonWrapperView.getButtonView() instanceof MultiLayerImageView) {
                View buttonView = blurButtonWrapperView.getButtonView();
                if (buttonView != null) {
                    multiLayerImageView = (MultiLayerImageView) buttonView;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.basebiz.widget.MultiLayerImageView");
                }
            } else {
                multiLayerImageView = null;
            }
            if (multiLayerImageView != null && !yt4.a(getActivity())) {
                COUIPopupListWindow cOUIPopupListWindow = this.E0;
                if (cOUIPopupListWindow == null) {
                    List<OverflowMenuItem> mutableListOf = CollectionsKt.mutableListOf(OverflowMenuItem.ITEM_SETTING);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableListOf, 10));
                    for (OverflowMenuItem overflowMenuItem : mutableListOf) {
                        arrayList.add(new PopupListItem.Builder().setId(overflowMenuItem.getId()).setTitle(context.getString(overflowMenuItem.getTitleRes())).build());
                    }
                    COUIPopupListWindow cOUIPopupListWindow2 = new COUIPopupListWindow(context);
                    cOUIPopupListWindow2.setItemList(arrayList);
                    cOUIPopupListWindow2.setOnItemClickListener(new AdapterView.OnItemClickListener(arrayList, this) { // from class: com.oplus.aiunit.vision.w3c
                        public final /* synthetic */ List b;
                        public final /* synthetic */ MainTabAlbumSetFragment c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
                            if (r12.hasSubMenu() == true) goto L_0x0035;
                         */
                        @Override // android.widget.AdapterView.OnItemClickListener
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final void onItemClick(android.widget.AdapterView r9, android.view.View r10, int r11, long r12) {
                            /*
                                r8 = this;
                                int r9 = com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment.I0
                                com.coui.appcompat.poplist.COUIPopupListWindow r9 = com.coui.appcompat.poplist.COUIPopupListWindow.this
                                java.lang.String r10 = "$this_apply"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
                                java.util.List r10 = r8.b
                                java.lang.String r12 = "$itemList"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r12)
                                com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment r8 = r8.c
                                java.lang.String r12 = "this$0"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r12)
                                boolean r12 = r9.isShowing()
                                if (r12 == 0) goto L_0x003a
                                java.util.List r12 = r9.getItemList()
                                if (r12 == 0) goto L_0x0034
                                java.lang.Object r12 = r12.get(r11)
                                com.coui.appcompat.poplist.PopupListItem r12 = (com.coui.appcompat.poplist.PopupListItem) r12
                                if (r12 == 0) goto L_0x0034
                                boolean r12 = r12.hasSubMenu()
                                r13 = 1
                                if (r12 != r13) goto L_0x0034
                                goto L_0x0035
                            L_0x0034:
                                r13 = 0
                            L_0x0035:
                                if (r13 != 0) goto L_0x003a
                                r9.dismiss()
                            L_0x003a:
                                java.lang.Object r9 = r10.get(r11)
                                com.coui.appcompat.poplist.PopupListItem r9 = (com.coui.appcompat.poplist.PopupListItem) r9
                                int r9 = r9.getId()
                                com.oplus.gallery.basebiz.uikit.toolbar.OverflowMenuItem r10 = com.oplus.gallery.basebiz.uikit.toolbar.OverflowMenuItem.ITEM_SETTING
                                int r10 = r10.getId()
                                if (r9 != r10) goto L_0x0078
                                com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry r9 = new com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry
                                java.lang.String r1 = r8.o0
                                java.lang.String r2 = "MainTabAlbumSetFragment"
                                r3 = 0
                                r4 = 0
                                r5 = 0
                                r6 = 28
                                r7 = 0
                                r0 = r9
                                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                                androidx.fragment.app.FragmentActivity r8 = r8.getActivity()
                                if (r8 == 0) goto L_0x0078
                                com.oplus.aiunit.vision.o79 r10 = new com.oplus.aiunit.vision.o79
                                r10.<init>()
                                r10.e(r8)
                                r10.f8198a = r9
                                java.util.HashMap r8 = r10.a()
                                r9 = 0
                                r10 = 12
                                r11 = 13
                                com.oplus.aiunit.vision.jxc.f(r11, r8, r9, r10)
                            L_0x0078:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w3c.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
                        }
                    });
                    cOUIPopupListWindow2.setUseBackgroundBlur(true);
                    cOUIPopupListWindow2.show(multiLayerImageView);
                    I3(multiLayerImageView, true);
                    cOUIPopupListWindow2.setOnDismissListener(new PopupWindow.OnDismissListener(multiLayerImageView) { // from class: com.oplus.aiunit.vision.x3c
                        public final /* synthetic */ MultiLayerImageView b;

                        {
                            this.b = r2;
                        }

                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            int i2 = MainTabAlbumSetFragment.I0;
                            MainTabAlbumSetFragment mainTabAlbumSetFragment = MainTabAlbumSetFragment.this;
                            Intrinsics.checkNotNullParameter(mainTabAlbumSetFragment, "this$0");
                            MultiLayerImageView multiLayerImageView2 = this.b;
                            Intrinsics.checkNotNullParameter(multiLayerImageView2, "$overflowButtonNonNull");
                            mainTabAlbumSetFragment.I3(multiLayerImageView2, false);
                        }
                    });
                    this.E0 = cOUIPopupListWindow2;
                } else if (cOUIPopupListWindow.isShowing()) {
                    cOUIPopupListWindow.dismiss();
                } else {
                    cOUIPopupListWindow.show(multiLayerImageView);
                    I3(multiLayerImageView, true);
                }
            }
        }
    }

    public final void E3() {
        BaseFragment baseFragment;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BaseFragment) {
            baseFragment = (BaseFragment) parentFragment;
        } else {
            baseFragment = null;
        }
        if (baseFragment != null) {
            baseFragment.w2(getResources().getConfiguration().orientation, getResources().getConfiguration().screenWidthDp, getResources().getConfiguration().screenHeightDp);
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final ViewGroup F1() {
        return null;
    }

    public final int F3(int i2) {
        Resources resources;
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(i2);
    }

    public final void G3(AlbumViewData albumViewData, int i2, View view, boolean z, float f2) {
        String str;
        View view2;
        boolean z2;
        boolean z3;
        float f3;
        View view3;
        View rootView;
        if (z) {
            D3(albumViewData);
        }
        if (albumViewData.getAlbumId() == pr4.s()) {
            str = "router://main/recycle_fragment";
        } else {
            str = "router://main/album_fragment";
        }
        int[] iArr = new int[2];
        int[] iArr2 = thj.n;
        if (i2 == 4 || i2 == 5 || view == null) {
            view2 = null;
            iArr2 = BaseFragment.B;
        } else {
            if (!(!i2() || (view3 = getView()) == null || (rootView = view3.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr);
            }
            view2 = view.findViewById(com.oplus.gallery.albumsetpage.R$id.base_album_set_item);
        }
        pkh pkh = new pkh(str);
        Bundle bundle = new Bundle();
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            z2 = supportedAbilities.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM);
        } else {
            z2 = false;
        }
        Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
        if (supportedAbilities2 != null) {
            z3 = supportedAbilities2.getBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM);
        } else {
            z3 = false;
        }
        if (z2) {
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "user_created_album");
        } else if (z3) {
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "non_system_app_album");
        } else if (((List) dm0.e.getValue()).contains(Integer.valueOf(albumViewData.getAlbumId()))) {
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "media_album");
            if (albumViewData.getAlbumId() == pr4.g()) {
                thc thc = g.f;
                bundle.putBundle("albumModelBundle.key", g.a.c(getContext()));
            }
        }
        bundle.putParcelable("albumViewData.key", albumViewData);
        SlotView slotView = (SlotView) view2;
        if (slotView != null) {
            bda bda = (bda) this.H0.getValue();
            if (bda != null) {
                f3 = (float) bda.l1();
            } else {
                f3 = 0.0f;
            }
            s58.L(bundle, new TriggerViewRectGetter(view, iArr, f3, false, 8, null), s58.D(slotView, f2), zln.e(slotView, 0, 3));
        }
        Unit unit = Unit.INSTANCE;
        BaseFragment.D2(this, null, 0, pkh, null, null, bundle, iArr2, 27);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        jkk jkk = this.h0;
        if (jkk != null) {
            jkk.H(sidePaneState);
        }
        ilc ilc = this.k0;
        if (ilc != null) {
            ilc.H(sidePaneState);
        }
        b4d b4d = this.j0;
        if (b4d != null) {
            b4d.H(sidePaneState);
        }
    }

    @Override // com.oplus.aiunit.vision.taa
    public final boolean I1() {
        RecyclerView recyclerView = this.f0;
        if (recyclerView == null) {
            return false;
        }
        int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        if (computeVerticalScrollRange - (recyclerView.getScrollY() + (recyclerView.computeVerticalScrollExtent() + computeVerticalScrollOffset)) > F3(com.oplus.gallery.basebiz.R$dimen.main_album_fragment_recycler_view_padding_bottom)) {
            return true;
        }
        return false;
    }

    public final void I3(MultiLayerImageView multiLayerImageView, boolean z) {
        if (!(multiLayerImageView instanceof MultiLayerImageView)) {
            kg8.H("MainTabAlbumSetFragment", 3, o4c.INSTANCE);
        } else {
            multiLayerImageView.c(z);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d6, code lost:
        if (r13.isShowing() == true) goto L_0x00da;
     */
    @Override // com.oplus.aiunit.vision.nda
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L1(int r13) {
        /*
        // Method dump skipped, instructions count: 244
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment.L1(int):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean L2() {
        return u();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        dj0 dj0;
        DynamicMapCover dynamicMapCover;
        View view2;
        MutableLiveData<MainTabAlbumSetViewModel.a> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        b4d b4d;
        AlbumRecycleView albumRecycleView;
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        int S2 = S2();
        if (ogj.q(S2) < 600) {
            dj0 = new uyk(S2);
        } else if (ogj.q(S2) < 840) {
            dj0 = new j0d(S2);
        } else {
            dj0 = new ekb(S2);
        }
        this.y0 = dj0;
        this.f0 = (RecyclerView) view.findViewById(com.oplus.gallery.albumsetpage.R$id.recycler_view);
        Context context = getContext();
        if (context == null) {
            context = view.getContext();
        }
        RecyclerView recyclerView = this.f0;
        k3a k3a = null;
        if (recyclerView != null) {
            recyclerView.setMotionEventSplittingEnabled(false);
            Intrinsics.checkNotNull(context);
            recyclerView.setLayoutManager(new GalleryLinearLayoutManager(context));
            MultiTypeListAdapter<uln, BaseViewHolder<uln>> multiTypeListAdapter = new MultiTypeListAdapter<>((jlb) this.m0.getValue(), new f(context, this));
            this.n0 = multiTypeListAdapter;
            recyclerView.setAdapter(multiTypeListAdapter);
            RecyclerView recyclerView2 = this.f0;
            if (recyclerView2 != null) {
                if (!(!recyclerView2.isComputingLayout())) {
                    recyclerView2 = null;
                }
                if (recyclerView2 != null) {
                    recyclerView2.addItemDecoration(new MainTabAlbumSetFragment$addItemDecoration$2$1((jlb) this.m0.getValue()));
                }
            }
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$initRecyclerView$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrollStateChanged(recyclerView3, i2);
                    if (i2 == 0) {
                        int i3 = MainTabAlbumSetFragment.I0;
                        TemplateFragment.a aVar = MainTabAlbumSetFragment.this.T;
                        if (aVar != null) {
                            aVar.E1(recyclerView3.computeVerticalScrollOffset(), recyclerView3);
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView3, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrolled(recyclerView3, i2, i3);
                    int computeVerticalScrollOffset = recyclerView3.computeVerticalScrollOffset();
                    MainTabAlbumSetFragment mainTabAlbumSetFragment = MainTabAlbumSetFragment.this;
                    mainTabAlbumSetFragment.e0 = computeVerticalScrollOffset;
                    TemplateFragment.a aVar = mainTabAlbumSetFragment.T;
                    if (aVar != null) {
                        aVar.V(computeVerticalScrollOffset);
                    }
                    bda bda = (bda) mainTabAlbumSetFragment.H0.getValue();
                    if (bda != null) {
                        bda.g(recyclerView3.computeVerticalScrollOffset(), false, true);
                    }
                }
            });
            if (recyclerView instanceof AlbumRecycleView) {
                albumRecycleView = (AlbumRecycleView) recyclerView;
            } else {
                albumRecycleView = null;
            }
            if (albumRecycleView != null) {
                albumRecycleView.setOnOverScrollListener(new e4c(this));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.c("MainTabAlbumSetFragment", 3, f4c.INSTANCE);
            }
            recyclerView.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() { // from class: com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment$initRecyclerView$1$5
                @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView recyclerView3, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "rv");
                    Intrinsics.checkNotNullParameter(motionEvent, "e");
                    return !MainTabAlbumSetFragment.this.u0;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final void onTouchEvent(RecyclerView recyclerView3, MotionEvent motionEvent) {
                    a92 a92;
                    Intrinsics.checkNotNullParameter(recyclerView3, "rv");
                    Intrinsics.checkNotNullParameter(motionEvent, "e");
                    MainTabAlbumSetFragment mainTabAlbumSetFragment = MainTabAlbumSetFragment.this;
                    if (!mainTabAlbumSetFragment.u0 && motionEvent.getAction() == 1 && (a92 = ((ti0) mainTabAlbumSetFragment.s0.getValue()).f) != null) {
                        a92.c();
                    }
                }
            });
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.u3c
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    boolean z;
                    int i10 = MainTabAlbumSetFragment.I0;
                    MainTabAlbumSetFragment mainTabAlbumSetFragment = MainTabAlbumSetFragment.this;
                    Intrinsics.checkNotNullParameter(mainTabAlbumSetFragment, "this$0");
                    if (view3.getWidth() != i8 - i6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bda bda = (bda) mainTabAlbumSetFragment.H0.getValue();
                    if (bda != null) {
                        bda.g(0, z, false);
                    }
                }
            });
        }
        MainTabAlbumSetViewModel mainTabAlbumSetViewModel = (MainTabAlbumSetViewModel) new ViewModelProvider(this).get(MainTabAlbumSetViewModel.class);
        this.g0 = mainTabAlbumSetViewModel;
        if (mainTabAlbumSetViewModel != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(mainTabAlbumSetViewModel, mainTabAlbumSetViewModel.getReloadTask(Dispatchers.INSTANCE), null, new w4c(mainTabAlbumSetViewModel, null), 2, null);
        }
        MainTabAlbumSetViewModel mainTabAlbumSetViewModel2 = this.g0;
        if (!(mainTabAlbumSetViewModel2 == null || (mutableLiveData2 = mainTabAlbumSetViewModel2.e) == null || (b4d = this.j0) == null)) {
            Intrinsics.checkNotNullParameter(mutableLiveData2, "isPictureEmptyLiveData");
            b4d.z = mutableLiveData2;
        }
        MainTabAlbumSetViewModel mainTabAlbumSetViewModel3 = this.g0;
        if (!(mainTabAlbumSetViewModel3 == null || (mutableLiveData = mainTabAlbumSetViewModel3.f) == null)) {
            mutableLiveData.observe(this, new q(new i4c(this)));
        }
        fma Z2 = Z2();
        if (!(Z2 == null || !g3() || (view2 = this.v) == null)) {
            new PageLayoutDisabledAdjust(this, Z2, h4c.INSTANCE).v(view2);
        }
        List<String> list = zu5.f13140a;
        View view3 = this.v;
        if (view3 != null) {
            new DropAlbumSetManager(this).f(view3);
        }
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.h(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
        if (!DynamicMapCover.p) {
            kg8.e("MainTabAlbumSetFragment", "initDynamicMapCover dynamic feature off, no need to init", null);
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.t0 = new DynamicMapCover(getActivity(), lifecycle);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R$id.map_layout);
        DynamicMapCover dynamicMapCover2 = this.t0;
        if (dynamicMapCover2 != null) {
            Intrinsics.checkNotNull(frameLayout);
            Intrinsics.checkNotNullParameter(frameLayout, "mapViewLayout");
            kg8.b("DynamicMapCover", 3, "configMapViewContainer, DynamicMapCover:" + dynamicMapCover2);
            dynamicMapCover2.n = frameLayout;
            Job unused3 = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(dynamicMapCover2.f13353a), Dispatchers.getIO(), null, new com.oplus.gallery.albumsetpage.map.c(dynamicMapCover2, null), 2, null);
        }
        if (this.x0 != null) {
            DynamicMapCover dynamicMapCover3 = this.t0;
            if (dynamicMapCover3 != null) {
                k3a = dynamicMapCover3.h;
            }
            if (k3a == null && (dynamicMapCover = this.t0) != null) {
                dynamicMapCover.h = this.x0;
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.albumset_tab_fragment;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        dj0 dj0;
        jkk jkk;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        kg8.c(this.d0, 3, new j(bVar));
        if (bVar.j.b() && (jkk = this.h0) != null) {
            int attrColor = COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorLabelTheme);
            COUITextView cOUITextView = jkk.e;
            if (cOUITextView != null) {
                cOUITextView.setTextColor(attrColor);
            }
        }
        if (bVar.f14055a.b()) {
            int S2 = S2();
            if (ogj.q(S2) < 600) {
                dj0 = new uyk(S2);
            } else if (ogj.q(S2) < 840) {
                dj0 = new j0d(S2);
            } else {
                dj0 = new ekb(S2);
            }
            this.y0 = dj0;
            jkk jkk2 = this.h0;
            if (jkk2 != null) {
                ikk ikk = jkk2.m;
                ikk.k();
                MultiTypeListAdapter<AlbumViewData, BaseViewHolder<AlbumViewData>> multiTypeListAdapter = ikk.g;
                if (multiTypeListAdapter != null) {
                    multiTypeListAdapter.notifyDataSetChanged();
                }
                Context context = jkk2.f4837a;
                int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.album_set_tab_commonly_used_module_padding_horizontal);
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.album_set_title_padding_horizontal);
                COUIRecyclerView cOUIRecyclerView = jkk2.g;
                if (cOUIRecyclerView != null) {
                    zln.r(cOUIRecyclerView, dimensionPixelOffset, 0, dimensionPixelOffset, 0, 10);
                }
                COUITextView cOUITextView2 = jkk2.f;
                if (cOUITextView2 != null) {
                    zln.r(cOUITextView2, dimensionPixelOffset2, 0, dimensionPixelOffset2, 0, 10);
                }
                COUITextView cOUITextView3 = jkk2.e;
                if (cOUITextView3 != null) {
                    cOUITextView3.setPaddingRelative(cOUITextView3.getPaddingStart(), cOUITextView3.getPaddingTop(), dimensionPixelOffset, cOUITextView3.getPaddingBottom());
                }
            }
            xfd xfd = this.i0;
            if (xfd != null) {
                xfd.i(true);
            }
            x5h x5h = this.l0;
            if (x5h != null) {
                x5h.j();
            }
            ilc ilc = this.k0;
            if (ilc != null) {
                ilc.w();
            }
            b4d b4d = this.j0;
            if (b4d != null) {
                b4d.w();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
        x5h x5h = this.l0;
        if (x5h != null) {
            x5h.j();
        }
        xfd xfd = this.i0;
        if (xfd != null) {
            xfd.i(true);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new e(this);
    }

    @Override // com.oplus.aiunit.vision.xna
    public final boolean j1() {
        if (nj1.c() || !u()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean j2() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String l0(String str) {
        String str2;
        Context context = getContext();
        if (context != null) {
            str2 = context.getString(R$string.main_fragment_title_all_album);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        onStatusBarClicked();
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int m1(String str) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void n() {
        new a7l.a((Object) getContext(), yn.a("jump_source", "3"), new pkh("router://search/search_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        boolean z = q9j.f8880a;
        z3c z3c = this.w0;
        Intrinsics.checkNotNullParameter(z3c, "safeBoxSwitchChangeListener");
        bq4.j("show_safe_box_album", z3c);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ti0 ti0 = (ti0) this.s0.getValue();
        di0 di0 = (di0) ti0.e.getValue();
        if (!Intrinsics.areEqual((Object) null, di0.d)) {
            di0.d = null;
        }
        ej0 f2 = di0.f();
        AlbumViewData albumViewData = di0.d;
        if (albumViewData != null) {
            f2.b = albumViewData;
        } else {
            f2.getClass();
        }
        di0.d().T();
        COUIPopupListWindow cOUIPopupListWindow = ((mxc) ti0.c.getValue()).f7367a;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        DynamicMapCover dynamicMapCover = this.t0;
        if (dynamicMapCover != null) {
            dynamicMapCover.f("onDestroy");
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new k(this, null), 2, null);
        this.x0 = null;
        COUIPopupListWindow cOUIPopupListWindow2 = this.E0;
        if (cOUIPopupListWindow2 != null) {
            cOUIPopupListWindow2.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        boolean z = q9j.f8880a;
        z3c z3c = this.w0;
        Intrinsics.checkNotNullParameter(z3c, "safeBoxSwitchChangeListener");
        bq4.k("show_safe_box_album", z3c);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        al2.b(new StringBuilder("initSdkAndTriggerCoverLoadIfNeed, isFirstTimeOnResumeCalled: "), this.v0, "MainTabAlbumSetFragment", 3);
        if (this.v0) {
            this.v0 = false;
            DynamicMapCover dynamicMapCover = this.t0;
            if (dynamicMapCover != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new g4c(dynamicMapCover, this, null), 2, null);
            }
        }
        RecyclerView recyclerView = this.f0;
        if (recyclerView != null) {
            int scrollY = recyclerView.getScrollY();
            TemplateFragment.a aVar = this.T;
            if (aVar != null) {
                aVar.V(scrollY);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        int i2;
        RecyclerView recyclerView = this.f0;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                Intrinsics.checkNotNull(layoutManager);
                i2 = qmi.a(layoutManager);
            } else {
                i2 = 0;
            }
            if (i2 == 0) {
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                if (computeVerticalScrollOffset > 0) {
                    recyclerView.smoothScrollBy(0, -computeVerticalScrollOffset);
                    return;
                }
                return;
            }
            recyclerView.scrollToPosition(RangesKt.coerceAtMost(i2, recyclerView.getChildCount()));
            recyclerView.post(new v3c(recyclerView, 0));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.taa
    public final boolean u() {
        int i2;
        RecyclerView recyclerView = this.f0;
        if (recyclerView != null) {
            i2 = recyclerView.computeVerticalScrollOffset();
        } else {
            i2 = 0;
        }
        if (i2 <= 0) {
            RecyclerView recyclerView2 = this.f0;
            if (recyclerView2 != null) {
                i2 = recyclerView2.getScrollY();
            } else {
                i2 = 0;
            }
        }
        if (i2 > F3(com.oplus.gallery.basebiz.R$dimen.main_tab_toolbar_bottom_padding)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int v() {
        return com.oplus.gallery.basebiz.R$color.base_blur_button_color_bottom_tab;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String x0(String str) {
        return "";
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        jkk jkk = this.h0;
        if (jkk != null) {
            jkk.y1(sidePaneState, f2);
        }
        ilc ilc = this.k0;
        if (ilc != null) {
            ilc.y1(sidePaneState, f2);
        }
        b4d b4d = this.j0;
        if (b4d != null) {
            b4d.y1(sidePaneState, f2);
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void J() {
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }
}
