package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bng;
import com.oplus.aiunit.vision.c6n;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gq2;
import com.oplus.aiunit.vision.iq2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kng;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.mq2;
import com.oplus.aiunit.vision.mr2;
import com.oplus.aiunit.vision.nq2;
import com.oplus.aiunit.vision.oq2;
import com.oplus.aiunit.vision.pq2;
import com.oplus.aiunit.vision.qla;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qq2;
import com.oplus.aiunit.vision.rq2;
import com.oplus.aiunit.vision.sq2;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.sye;
import com.oplus.aiunit.vision.tq2;
import com.oplus.aiunit.vision.uq2;
import com.oplus.aiunit.vision.vq2;
import com.oplus.aiunit.vision.wmg;
import com.oplus.aiunit.vision.wq2;
import com.oplus.aiunit.vision.xmg;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.AbsSection;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: CShotPagerSection.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection;", "Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "Lcom/oplus/gallery/cshot_page/ui/CShotFragment;", "Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", com.baidu.mapauto.auth.net.a.b, "b", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
@SourceDebugExtension({"SMAP\nCShotPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPagerSection.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,717:1\n670#1,8:718\n670#1,8:739\n1#2:726\n350#3:727\n341#3:728\n359#3,10:729\n40#3:747\n56#3:748\n*S KotlinDebug\n*F\n+ 1 CShotPagerSection.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection\n*L\n237#1:718,8\n639#1:739,8\n606#1:727\n607#1:728\n607#1:729,10\n369#1:747\n369#1:748\n*E\n"})
/* loaded from: classes8.dex */
public final class CShotPagerSection extends AbsSection<CShotFragment, CShotViewModel> {
    public View c;
    public View d;
    public PhotoPager e;
    public View f;
    public int g;
    public boolean h;
    public gq2 j;
    public int k;
    public int l;
    public int m;
    public int n;
    public float o;
    public boolean q;
    public final CShotPagerSection$coverPreviewShotObserver$1 s;
    public final b i = new b();
    public int p = -1;
    public float r = 1.0f;
    public final sye t = new sye(this, 4);
    public final iq2 u = new iq2(this, 0);

    /* compiled from: CShotPagerSection.kt */
    /* loaded from: classes8.dex */
    public final class a extends kng {
        public final /* synthetic */ CShotPagerSection b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CShotPagerSection cShotPagerSection, PhotoPager photoPager) {
            super(photoPager);
            Intrinsics.checkNotNullParameter(photoPager, "pager");
            this.b = cShotPagerSection;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean b(int i, ky8 ky8) {
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            return true;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean e(int i) {
            CShotPagerSection cShotPagerSection = this.b;
            cShotPagerSection.getClass();
            kg8.e("CShotPagerSection", "[onItemClicked] slot=" + i, null);
            mr2 mr2 = cShotPagerSection.D().Y().f;
            qlc invoke = mr2.c.invoke(Integer.valueOf(i));
            if (invoke == null) {
                return true;
            }
            if (!mr2.b(i)) {
                qla<fue> qla = mr2.g;
                if (qla == null) {
                    return true;
                }
                fue fue = invoke.b;
                Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                qla.f(i, fue);
                return true;
            }
            qla<fue> qla2 = mr2.g;
            if (qla2 == null) {
                return true;
            }
            fue fue2 = invoke.b;
            Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
            qla2.a(i, fue2);
            return true;
        }

        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        public final boolean i(int i, boolean z) {
            this.f6394a.setUserInputEnabled(!z);
            return k();
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0052  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0062  */
        @Override // com.oplus.aiunit.vision.kng, com.oplus.aiunit.vision.tfg
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean n(int r2, com.oplus.aiunit.vision.ky8 r3, float r4, float r5, float r6, float r7, float r8, float r9) {
            /*
                r1 = this;
                java.lang.String r4 = "animControl"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
                com.oplus.gallery.photopager.PhotoPager r3 = r1.f6394a
                com.oplus.gallery.photopager.d r3 = r3.k(r2)
                r4 = 0
                if (r3 == 0) goto L_0x0017
                android.view.ViewGroup r5 = r3.d
                if (r5 == 0) goto L_0x0017
                float r5 = r5.getTranslationZ()
                goto L_0x0018
            L_0x0017:
                r5 = r4
            L_0x0018:
                com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection r1 = r1.b
                r1.o = r5
                r6 = 1120403456(0x42c80000, float:100.0)
                int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                if (r7 < 0) goto L_0x0023
                goto L_0x0024
            L_0x0023:
                r4 = r5
            L_0x0024:
                r1.o = r4
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L_0x004f
                android.view.ViewGroup r7 = r3.d
                if (r7 == 0) goto L_0x004f
                android.graphics.Rect r8 = new android.graphics.Rect
                r8.<init>()
                boolean r9 = r7.getLocalVisibleRect(r8)
                if (r9 == 0) goto L_0x004f
                int r9 = r8.width()
                int r0 = r7.getWidth()
                if (r9 != r0) goto L_0x004f
                int r8 = r8.height()
                int r7 = r7.getHeight()
                if (r8 != r7) goto L_0x004f
                r7 = r4
                goto L_0x0050
            L_0x004f:
                r7 = r5
            L_0x0050:
                if (r7 != 0) goto L_0x0062
                if (r3 != 0) goto L_0x0055
                goto L_0x0059
            L_0x0055:
                com.oplus.aiunit.vision.gwk r1 = r3.e
                r1.i = r5
            L_0x0059:
                com.oplus.gallery.cshot_page.ui.section.cshotpagersection.a r1 = com.oplus.gallery.cshot_page.ui.section.cshotpagersection.a.INSTANCE
                java.lang.String r2 = "CShotPagerSection"
                r3 = 3
                com.oplus.aiunit.vision.kg8.H(r2, r3, r1)
                return r5
            L_0x0062:
                android.view.View r5 = r1.d
                if (r5 == 0) goto L_0x006b
                com.oplus.aiunit.vision.sye r7 = r1.t
                r5.removeCallbacks(r7)
            L_0x006b:
                int r5 = r1.p
                r7 = -1
                r8 = 0
                if (r5 == r7) goto L_0x0088
                if (r5 == r2) goto L_0x0088
                com.oplus.gallery.photopager.PhotoPager r7 = r1.e
                if (r7 == 0) goto L_0x007c
                com.oplus.gallery.photopager.d r5 = r7.k(r5)
                goto L_0x007d
            L_0x007c:
                r5 = r8
            L_0x007d:
                if (r5 == 0) goto L_0x0088
                float r7 = r1.o
                android.view.ViewGroup r5 = r5.d
                if (r5 == 0) goto L_0x0088
                r5.setTranslationZ(r7)
            L_0x0088:
                if (r3 == 0) goto L_0x008d
                java.lang.Object r5 = r3.g
                goto L_0x008e
            L_0x008d:
                r5 = r8
            L_0x008e:
                boolean r7 = r5 instanceof com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.C0756d
                if (r7 == 0) goto L_0x0095
                com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$d r5 = (com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.C0756d) r5
                goto L_0x0096
            L_0x0095:
                r5 = r8
            L_0x0096:
                if (r5 == 0) goto L_0x009a
                com.oplus.aiunit.vision.hq2 r8 = r5.d
            L_0x009a:
                if (r8 != 0) goto L_0x009d
                goto L_0x00a3
            L_0x009d:
                r5 = 4
                com.oplus.gallery.cshot_page.widget.CShotAppUiObserverCheckBox r7 = r8.b
                r7.setVisibility(r5)
            L_0x00a3:
                if (r3 == 0) goto L_0x00ac
                android.view.ViewGroup r5 = r3.d
                if (r5 == 0) goto L_0x00ac
                r5.setTranslationZ(r6)
            L_0x00ac:
                android.view.View r5 = r1.d
                if (r5 != 0) goto L_0x00b1
                goto L_0x00b4
            L_0x00b1:
                r5.setTranslationZ(r6)
            L_0x00b4:
                if (r3 != 0) goto L_0x00b7
                goto L_0x00bb
            L_0x00b7:
                com.oplus.aiunit.vision.gwk r3 = r3.e
                r3.l = r4
            L_0x00bb:
                r1.q = r4
                r1.p = r2
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection.a.n(int, com.oplus.aiunit.vision.ky8, float, float, float, float, float, float):boolean");
        }
    }

    /* compiled from: CShotPagerSection.kt */
    @SourceDebugExtension({"SMAP\nCShotPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPagerSection.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection$DiffCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,717:1\n1#2:718\n*E\n"})
    /* loaded from: classes8.dex */
    public final class b implements c6n {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void a(int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                gq2 gq2 = CShotPagerSection.this.j;
                if (gq2 != null) {
                    gq2.e(i + i3);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onInserted(int i, int i2) {
            gq2 gq2 = CShotPagerSection.this.j;
            if (gq2 != null) {
                gq2.f13059a.a(new wmg(i, i2));
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onMoved(int i, int i2) {
            gq2 gq2 = CShotPagerSection.this.j;
            if (gq2 != null) {
                gq2.f13059a.a(new bng(i, i2));
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onRemoved(int i, int i2) {
            gq2 gq2 = CShotPagerSection.this.j;
            if (gq2 != null) {
                gq2.f13059a.a(new xmg(i, i2));
            }
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 CShotPagerSection.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection\n*L\n1#1,432:1\n370#2:433\n670#2,8:434\n371#2:442\n*S KotlinDebug\n*F\n+ 1 CShotPagerSection.kt\ncom/oplus/gallery/cshot_page/ui/section/cshotpagersection/CShotPagerSection\n*L\n370#1:434,8\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CShotPagerSection f13911a;

        public c(CShotPagerSection cShotPagerSection) {
            this.f13911a = cShotPagerSection;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            View view2;
            view.removeOnLayoutChangeListener(this);
            PhotoPager photoPager = this.f13911a.e;
            if (photoPager != null) {
                int childCount = photoPager.getChildCount();
                int i9 = 0;
                while (true) {
                    if (i9 >= childCount) {
                        view2 = null;
                        break;
                    }
                    view2 = photoPager.getChildAt(i9);
                    if (view2 != null) {
                        Intrinsics.checkNotNull(view2);
                        if (view2 instanceof ViewPager) {
                            break;
                        }
                    }
                    i9++;
                }
                ViewPager viewPager = (ViewPager) view2;
                if (viewPager != null) {
                    viewPager.f();
                }
            }
        }
    }

    /* compiled from: CShotPagerSection.kt */
    /* loaded from: classes8.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13913a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13913a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13913a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13913a;
        }

        public final int hashCode() {
            return this.f13913a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13913a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CShotPagerSection(cla<CShotFragment, CShotViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.s = new CShotPagerSection$coverPreviewShotObserver$1(this, cla);
    }

    public static final void W(CShotPagerSection cShotPagerSection) {
        int i;
        int i2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i4;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i7;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        int i8;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        int i9;
        Resources resources;
        View view2 = cShotPagerSection.d;
        int i10 = 0;
        if (view2 != null) {
            i = view2.getMeasuredWidth();
        } else {
            i = 0;
        }
        int X = i - cShotPagerSection.X();
        View view3 = cShotPagerSection.d;
        if (view3 != null) {
            i2 = (view3.getMeasuredHeight() - view3.getPaddingTop()) - view3.getPaddingBottom();
        } else {
            i2 = 0;
        }
        RecyclerView recyclerView = null;
        if (X < 0 || i2 < 0) {
            kg8.z("CShotPagerSection", null, new qq2(X, i2));
            return;
        }
        Context B = cShotPagerSection.B();
        if (B == null || (resources = B.getResources()) == null) {
            i3 = 0;
        } else {
            i3 = resources.getDimensionPixelSize(R$dimen.photopage_toolbar_min_height);
        }
        int Z = cShotPagerSection.Z();
        int Y = cShotPagerSection.Y();
        float g = cShotPagerSection.D().Y().g();
        float f = (float) ((i2 - Z) - Y);
        if (Float.isNaN(g)) {
            g = cShotPagerSection.r;
        }
        int coerceAtMost = RangesKt.coerceAtMost((int) (f * g), X);
        if (coerceAtMost == cShotPagerSection.m && i2 == cShotPagerSection.n) {
            kg8.i("CShotPagerSection", rq2.INSTANCE, 2);
            return;
        }
        cShotPagerSection.m = coerceAtMost;
        cShotPagerSection.n = i2;
        PhotoPager photoPager = cShotPagerSection.e;
        if (photoPager != null) {
            ViewGroup.LayoutParams layoutParams = photoPager.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i4 = marginLayoutParams.topMargin;
            } else {
                i4 = 0;
            }
            if (i4 - i3 < 0) {
                i5 = 0;
            } else {
                ViewGroup.LayoutParams layoutParams2 = photoPager.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams2;
                } else {
                    marginLayoutParams5 = null;
                }
                if (marginLayoutParams5 != null) {
                    i9 = marginLayoutParams5.topMargin;
                } else {
                    i9 = 0;
                }
                i5 = i9 - i3;
            }
            ViewGroup.LayoutParams layoutParams3 = photoPager.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                i6 = marginLayoutParams2.leftMargin;
            } else {
                i6 = 0;
            }
            ViewGroup.LayoutParams layoutParams4 = photoPager.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            } else {
                marginLayoutParams3 = null;
            }
            if (marginLayoutParams3 != null) {
                i7 = marginLayoutParams3.rightMargin;
            } else {
                i7 = 0;
            }
            ViewGroup.LayoutParams layoutParams5 = photoPager.getLayoutParams();
            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
            } else {
                marginLayoutParams4 = null;
            }
            if (marginLayoutParams4 != null) {
                i8 = marginLayoutParams4.bottomMargin;
            } else {
                i8 = 0;
            }
            zln.o(photoPager, i6, i5, i7, i8);
            photoPager.setPageWidth(coerceAtMost);
            photoPager.getLayoutParams().height = i2;
            int childCount = photoPager.getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    view = null;
                    break;
                }
                view = photoPager.getChildAt(i11);
                if (view != null) {
                    Intrinsics.checkNotNull(view);
                    if (view instanceof ViewPager) {
                        break;
                    }
                }
                i11++;
            }
            ViewPager viewPager = (ViewPager) view;
            if (viewPager != null) {
                int childCount2 = viewPager.getChildCount();
                while (true) {
                    if (i10 >= childCount2) {
                        break;
                    }
                    View childAt = viewPager.getChildAt(i10);
                    if (childAt != null) {
                        Intrinsics.checkNotNull(childAt);
                        if (childAt instanceof RecyclerView) {
                            recyclerView = (RecyclerView) childAt;
                            break;
                        }
                    }
                    i10++;
                }
            }
            if (recyclerView != null) {
                recyclerView.setPaddingRelative(recyclerView.getPaddingLeft(), Z, recyclerView.getPaddingRight(), Y);
            }
            photoPager.requestLayout();
            kg8.i("CShotPagerSection", new sq2(coerceAtMost, i2), 2);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        PhotoPager photoPager = this.e;
        if (photoPager == null) {
            return;
        }
        if (bVar.d.f14056a.intValue() <= 540) {
            photoPager.setForeground(ResourcesCompat.getDrawable(photoPager.getResources(), R$drawable.photopage_foreground_cshoe_fade, null));
        } else {
            photoPager.setForeground(null);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        PhotoPager photoPager = this.e;
        if (photoPager != null) {
            photoPager.setAdapter(null);
        }
        ((CShotViewModel) this.f13946a.B0()).W().f.removeObserver(this.s);
        D().Y().f.e = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = view.findViewById(R$id.tool_bar_container);
        this.d = view.findViewById(R$id.cshot_pager_layout);
        this.f = view.findViewById(R$id.cshot_bottom_layout);
        this.j = new gq2(this, D(), new mq2(this), new nq2(this, view));
        PhotoPager photoPager = (PhotoPager) view.findViewById(R$id.cshot_pager);
        this.k = photoPager.getResources().getDimensionPixelOffset(R$dimen.photopage_cshot_page_padding_horizontal);
        this.l = photoPager.getResources().getDimensionPixelOffset(R$dimen.photopage_cshot_page_padding_horizontal_min);
        int dimensionPixelOffset = photoPager.getResources().getDimensionPixelOffset(R$dimen.photopage_cshot_page_pager_item_margin);
        Intrinsics.checkNotNull(photoPager);
        int childCount = photoPager.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                view2 = null;
                break;
            }
            view2 = photoPager.getChildAt(i);
            if (view2 != null) {
                Intrinsics.checkNotNull(view2);
                if (view2 instanceof ViewPager) {
                    break;
                }
            }
            i++;
        }
        ViewPager viewPager = (ViewPager) view2;
        if (viewPager != null) {
            viewPager.setPageTransformer(new com.oplus.gallery.photopager.viewpager.widget.b(dimensionPixelOffset));
        }
        photoPager.setHostLifecycle(this);
        photoPager.setAdapter(this.j);
        D().Y().f.e = new oq2(this);
        photoPager.f15177a.l();
        photoPager.setPagerMotionCallback(new a(this, photoPager));
        photoPager.setOnTouchEventCallback(new pq2(this));
        this.e = photoPager;
        b0();
        if (!D().V().e) {
            cla<PageArch, PageViewModel> cla = this.f13946a;
            ((CShotViewModel) cla.B0()).W().f.observe((LifecycleOwner) cla.w1(), this.s);
        }
        D().getActiveInfoLiveData().observe(this, new d(new c(this)));
        D().z.observe(this, new d(new tq2(this)));
        D().Y().j.observe(this, new d(new uq2(this)));
        D().x.observe(this, new d(new vq2(this)));
        D().getShouldExit().observe(this, new d(new wq2(this)));
    }

    public final int X() {
        int i;
        View view = this.d;
        if (view != null) {
            i = view.getWidth();
        } else {
            i = 0;
        }
        int i2 = this.k;
        if (i <= i2) {
            return this.l;
        }
        return i2;
    }

    public final int Y() {
        Resources resources;
        View view = this.f;
        int i = 0;
        if (view == null) {
            return 0;
        }
        Context B = B();
        if (!(B == null || (resources = B.getResources()) == null)) {
            i = resources.getDimensionPixelSize(R$dimen.photopage_cshot_page_margin_bottom);
        }
        return i + view.getMeasuredHeight();
    }

    public final int Z() {
        Resources resources;
        int i;
        Context B = B();
        if (B == null || (resources = B.getResources()) == null) {
            return 0;
        }
        if (((CShotFragment) this.f13946a.w1()).B3()) {
            i = resources.getDimensionPixelSize(R$dimen.photopage_cshot_top_menu_top_padding_default);
        } else {
            i = resources.getDimensionPixelSize(R$dimen.photopage_cshot_top_menu_top_padding_no_status_bar);
        }
        return i + resources.getDimensionPixelSize(R$dimen.photopage_toolbar_min_height) + resources.getDimensionPixelSize(R$dimen.photopage_cshot_page_margin_top);
    }

    public final void a0(int i) {
        sum.a("[notifyPhotoSlotFocusChanged] slot=", i, "CShotPagerSection", null);
        if (this.h && i >= 0) {
            Integer value = D().x.getValue();
            if (value == null) {
                value = -1;
            }
            if (value.intValue() != i) {
                CShotViewModel D = D();
                D.x.setValue(Integer.valueOf(i));
                Integer value2 = D.y.getValue();
                if (value2 != null) {
                    D.a0(i, value2.intValue());
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0026, code lost:
        if (r0 != null) goto L_0x0048;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b0() {
        /*
            r9 = this;
            boolean r0 = r9.h
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.Object r0 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r0 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.x
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0029
            r4 = -1
            int r5 = r0.intValue()
            if (r5 == r4) goto L_0x0021
            r4 = r2
            goto L_0x0022
        L_0x0021:
            r4 = r3
        L_0x0022:
            if (r4 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r0 = r1
        L_0x0026:
            if (r0 == 0) goto L_0x0029
            goto L_0x0048
        L_0x0029:
            java.lang.Object r0 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r0 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r0
            com.oplus.aiunit.vision.so2 r0 = r0.W()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.so2$a> r0 = r0.d
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.so2$a r0 = (com.oplus.aiunit.vision.so2.a) r0
            if (r0 == 0) goto L_0x0044
            int r0 = r0.d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x0048
        L_0x0044:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
        L_0x0048:
            int r0 = r0.intValue()
            java.lang.Object r4 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r4 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r4
            int r4 = r4.getTotalSize()
            java.lang.String r5 = ", "
            java.lang.String r6 = "[setupPhotoPagerSelection] setVisibleRange("
            java.lang.String r7 = "CShotPagerSection"
            if (r4 > r0) goto L_0x007d
            java.lang.String r2 = "), excepted focus slot: "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.bl2.a(r6, r0, r5, r0, r2)
            r2.append(r0)
            java.lang.String r3 = ", totalSize not satisfied"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.e(r7, r2, r1)
            java.lang.Object r9 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r9 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r9
            r9.setVisibleRange(r0, r0)
            return
        L_0x007d:
            java.lang.String r4 = "excepted focus slot: "
            java.lang.String r8 = ", current selection: "
            java.lang.StringBuilder r4 = com.oplus.aiunit.vision.be8.a(r4, r0, r8)
            com.oplus.gallery.photopager.PhotoPager r8 = r9.e
            if (r8 == 0) goto L_0x0092
            int r8 = r8.getCurrentSelection()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L_0x0093
        L_0x0092:
            r8 = r1
        L_0x0093:
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.Object r8 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r8 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r8
            com.oplus.aiunit.vision.uvd r8 = r8.A
            java.lang.Object r8 = r8.b(r0)
            com.oplus.aiunit.vision.vbb r8 = (com.oplus.aiunit.vision.vbb) r8
            if (r8 != 0) goto L_0x00db
            java.lang.String r2 = "), "
            java.lang.StringBuilder r2 = com.oplus.aiunit.vision.bl2.a(r6, r0, r5, r0, r2)
            r2.append(r4)
            java.lang.String r4 = ", viewData is null"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.e(r7, r2, r1)
            java.lang.Object r1 = r9.D()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r1 = (com.oplus.gallery.cshot_page.viewmodel.CShotViewModel) r1
            r1.setVisibleRange(r0, r0)
            com.oplus.gallery.photopager.PhotoPager r9 = r9.e
            if (r9 == 0) goto L_0x00da
            int r1 = r9.getCurrentSelection()
            if (r1 == r0) goto L_0x00da
            com.oplus.aiunit.vision.jq2 r1 = new com.oplus.aiunit.vision.jq2
            r1.<init>(r0, r3, r9)
            r9.post(r1)
        L_0x00da:
            return
        L_0x00db:
            java.lang.String r5 = "[setupPhotoPagerSelection] refresh views, "
            com.oplus.aiunit.vision.if3.b(r5, r4, r7, r1)
            r9.h = r2
            r9.a0(r0)
            com.oplus.gallery.photopager.PhotoPager r9 = r9.e
            if (r9 == 0) goto L_0x00f7
            int r1 = r9.getCurrentSelection()
            if (r1 == r0) goto L_0x00f7
            com.oplus.aiunit.vision.kq2 r1 = new com.oplus.aiunit.vision.kq2
            r1.<init>(r0, r3, r9)
            r9.post(r1)
        L_0x00f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection.b0():void");
    }
}
