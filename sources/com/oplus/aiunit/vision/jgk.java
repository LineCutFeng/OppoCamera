package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.zhk;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class jgk extends Lambda implements Function1<zhk, Unit> {
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jgk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(1);
        this.this$0 = sharedAlbumTimelineFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zhk zhk) {
        invoke(zhk);
        return Unit.INSTANCE;
    }

    public final void invoke(zhk zhk) {
        boolean z;
        boolean z2;
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        Intrinsics.checkNotNull(zhk);
        int i = SharedAlbumTimelineFragment.y1;
        sharedAlbumTimelineFragment.getClass();
        kg8.c("SharedAlbumTimelineFragment", 3, new yfk(zhk));
        if (zhk instanceof zhk.a) {
            zhk.a aVar = (zhk.a) zhk;
            ufk ufk = new ufk(sharedAlbumTimelineFragment);
            FragmentActivity activity = sharedAlbumTimelineFragment.getActivity();
            if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
                ufk.invoke();
            }
            Set<fue> selectedItems = sharedAlbumTimelineFragment.Q3().getSelectedItems();
            FragmentActivity activity2 = sharedAlbumTimelineFragment.getActivity();
            if (activity2 != null) {
                er4.a aVar2 = new er4.a(activity2);
                String str = aVar.b;
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
                cOUIAlertDialogBuilder.setMessage((CharSequence) str);
                cOUIAlertDialogBuilder.setNeutralButton((CharSequence) aVar.c, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(selectedItems) { // from class: com.oplus.aiunit.vision.sfk
                    public final /* synthetic */ Set b;

                    {
                        this.b = r2;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        int i3 = SharedAlbumTimelineFragment.y1;
                        SharedAlbumTimelineFragment sharedAlbumTimelineFragment2 = SharedAlbumTimelineFragment.this;
                        Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment2, "this$0");
                        Set set = this.b;
                        Intrinsics.checkNotNullParameter(set, "$selectedItems");
                        sharedAlbumTimelineFragment2.Q3().exitSelectionMode();
                        SharedAlbumTimelineViewModel Q4 = sharedAlbumTimelineFragment2.Q4();
                        Q4.getClass();
                        Intrinsics.checkNotNullParameter(set, "selected");
                        Job unused = BuildersKt__Builders_commonKt.launch$default(Q4, Dispatchers.getIO(), null, new ygk(Q4, set, null), 2, null);
                        SharedAlbumTimelineViewModel Q42 = sharedAlbumTimelineFragment2.Q4();
                        Q42.getClass();
                        Intrinsics.checkNotNullParameter(set, "selected");
                        Intrinsics.checkNotNullParameter(IndexProtocol.METHOD_DELETE, "button");
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(Q42, Dispatchers.getIO(), null, new ihk(set, Q42, IndexProtocol.METHOD_DELETE, null), 2, null);
                    }
                });
                cOUIAlertDialogBuilder.setNegativeButton((CharSequence) aVar.d, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(selectedItems) { // from class: com.oplus.aiunit.vision.tfk
                    public final /* synthetic */ Set b;

                    {
                        this.b = r2;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        int i3 = SharedAlbumTimelineFragment.y1;
                        SharedAlbumTimelineFragment sharedAlbumTimelineFragment2 = SharedAlbumTimelineFragment.this;
                        Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment2, "this$0");
                        Set set = this.b;
                        Intrinsics.checkNotNullParameter(set, "$selectedItems");
                        SharedAlbumTimelineViewModel Q4 = sharedAlbumTimelineFragment2.Q4();
                        Q4.getClass();
                        Intrinsics.checkNotNullParameter(set, "selected");
                        Intrinsics.checkNotNullParameter(TrackHelper.KEY_CANCEL, "button");
                        Job unused = BuildersKt__Builders_commonKt.launch$default(Q4, Dispatchers.getIO(), null, new ihk(set, Q4, TrackHelper.KEY_CANCEL, null), 2, null);
                    }
                });
                aVar2.j(aVar.f13008a);
                aVar2.a().k();
            }
        } else if (zhk instanceof zhk.h) {
            sharedAlbumTimelineFragment.T4(zhk, new zfk(sharedAlbumTimelineFragment), sgk.INSTANCE);
        } else {
            boolean z3 = false;
            if (zhk instanceof zhk.d) {
                SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = sharedAlbumTimelineFragment.o1;
                if (sharedAlbumTimelineTopTipView != null) {
                    sharedAlbumTimelineTopTipView.a(false);
                }
                sharedAlbumTimelineFragment.T4(zhk, new agk(sharedAlbumTimelineFragment), sgk.INSTANCE);
                return;
            }
            boolean z4 = true;
            if (zhk instanceof zhk.c) {
                zhk.c cVar = (zhk.c) zhk;
                int i2 = cVar.f;
                int i3 = cVar.e;
                if (i2 == i3) {
                    h6i h6i = sharedAlbumTimelineFragment.u1;
                    if (h6i != null) {
                        h6i.o(i2);
                    }
                    ufk ufk2 = new ufk(sharedAlbumTimelineFragment);
                    FragmentActivity activity3 = sharedAlbumTimelineFragment.getActivity();
                    if (activity3 == null || (!activity3.isFinishing() && !activity3.isDestroyed())) {
                        ufk2.invoke();
                        return;
                    }
                    return;
                }
                if (i2 == 0) {
                    if (cVar.f13008a.length() > 0) {
                        ufk ufk3 = new ufk(sharedAlbumTimelineFragment);
                        FragmentActivity activity4 = sharedAlbumTimelineFragment.getActivity();
                        if (activity4 == null || (!activity4.isFinishing() && !activity4.isDestroyed())) {
                            ufk3.invoke();
                        }
                        FragmentActivity activity5 = sharedAlbumTimelineFragment.getActivity();
                        if (activity5 != null) {
                            h6i.a aVar3 = new h6i.a(activity5, true);
                            aVar3.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new xo3(sharedAlbumTimelineFragment, 3));
                            aVar3.e = i3;
                            aVar3.j(cVar.f13008a);
                            aVar3.f(false);
                            h6i k = aVar3.a();
                            k.k();
                            sharedAlbumTimelineFragment.u1 = k;
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb = new StringBuilder("showLoadingDialog progress = ");
                int i4 = cVar.f;
                d3c.a(sb, i4, "SharedAlbumTimelineFragment", null);
                h6i h6i2 = sharedAlbumTimelineFragment.u1;
                if (h6i2 != null) {
                    h6i2.o(i4);
                }
            } else if (zhk instanceof zhk.g) {
                sharedAlbumTimelineFragment.T4(zhk, new bgk(sharedAlbumTimelineFragment), new cgk(sharedAlbumTimelineFragment));
            } else if (zhk instanceof zhk.f) {
                SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView2 = sharedAlbumTimelineFragment.o1;
                if (sharedAlbumTimelineTopTipView2 != null) {
                    sharedAlbumTimelineTopTipView2.a(false);
                }
                sharedAlbumTimelineFragment.T4(zhk, new dgk(sharedAlbumTimelineFragment), new egk(sharedAlbumTimelineFragment));
            } else if (zhk instanceof zhk.e) {
                sharedAlbumTimelineFragment.T4(zhk, new fgk(sharedAlbumTimelineFragment), new ggk(sharedAlbumTimelineFragment));
            } else {
                if (zhk instanceof zhk.k) {
                    z = true;
                } else {
                    z = zhk instanceof zhk.m;
                }
                if (z) {
                    SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView3 = sharedAlbumTimelineFragment.o1;
                    if (sharedAlbumTimelineTopTipView3 != null) {
                        sharedAlbumTimelineTopTipView3.a(false);
                    }
                    sharedAlbumTimelineFragment.T4(zhk, new wfk(sharedAlbumTimelineFragment), new xfk(sharedAlbumTimelineFragment));
                } else if (zhk instanceof zhk.i) {
                    if (zhk.b.length() > 0) {
                        z3 = true;
                    }
                    if (z3) {
                        kim.h(zhk.b);
                        FragmentActivity activity6 = sharedAlbumTimelineFragment.getActivity();
                        if (activity6 != null) {
                            activity6.onBackPressed();
                        }
                    }
                } else {
                    boolean z5 = zhk instanceof zhk.l;
                    if (z5) {
                        z2 = true;
                    } else {
                        z2 = zhk instanceof zhk.b;
                    }
                    if (!z2) {
                        z4 = zhk instanceof zhk.j;
                    }
                    if (!z4) {
                        return;
                    }
                    if (z5) {
                        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView4 = sharedAlbumTimelineFragment.o1;
                        if (sharedAlbumTimelineTopTipView4 != null) {
                            sharedAlbumTimelineTopTipView4.b(new tgk(sharedAlbumTimelineTopTipView4, sharedAlbumTimelineFragment), zhk.f13008a, zhk.c);
                        }
                    } else if (zhk instanceof zhk.b) {
                        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView5 = sharedAlbumTimelineFragment.o1;
                        if (sharedAlbumTimelineTopTipView5 != null) {
                            sharedAlbumTimelineTopTipView5.b(new ugk(sharedAlbumTimelineTopTipView5, sharedAlbumTimelineFragment), zhk.f13008a, zhk.c);
                        }
                    } else if (zhk instanceof zhk.j) {
                        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView6 = sharedAlbumTimelineFragment.o1;
                        if (sharedAlbumTimelineTopTipView6 != null) {
                            sharedAlbumTimelineTopTipView6.b(new vgk(sharedAlbumTimelineTopTipView6), zhk.f13008a, zhk.c);
                        }
                    } else {
                        kg8.e("SharedAlbumTimelineFragment", "showTopTipView", null);
                    }
                }
            }
        }
    }
}
