package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.sharedalbumpage.ui.binding.InviteRecordViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.sharealbum.bean.ActivityItem;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: DynamicInviteRecordViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class gz5 extends bob<rv1<n06>> {
    public final Fragment f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gz5(Context context, Fragment fragment) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = fragment;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new gz5(context, this.f);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        InviteRecordViewHolder inviteRecordViewHolder;
        n06 n06;
        du duVar;
        ActivityItem activityItem;
        Object obj;
        Unit unit;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        if (baseListViewHolder instanceof InviteRecordViewHolder) {
            inviteRecordViewHolder = (InviteRecordViewHolder) baseListViewHolder;
        } else {
            inviteRecordViewHolder = null;
        }
        if (inviteRecordViewHolder != null) {
            if (rv1 != null) {
                n06 = (n06) rv1.f9641a;
            } else {
                n06 = null;
            }
            if (n06 instanceof du) {
                duVar = (du) n06;
            } else {
                duVar = null;
            }
            if (duVar != null && (activityItem = duVar.b) != null) {
                Context context = inviteRecordViewHolder.f15517a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                inviteRecordViewHolder.g.setText(vck.b(activityItem.getCreateTime(), context));
                try {
                    Result.Companion companion = Result.Companion;
                    String msg = activityItem.getMsg();
                    if (msg != null) {
                        inviteRecordViewHolder.E(activityItem, new JSONObject(msg));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.m99constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                if (r2 != null) {
                    n4c.b(r2, new StringBuilder("bind error: "), "InviteRecordViewHolder", null);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_invite_record, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    /* renamed from: k */
    public final BaseListViewHolder<rv1<n06>> f(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        p(j(viewGroup, i));
        return new InviteRecordViewHolder(i(), this);
    }
}
