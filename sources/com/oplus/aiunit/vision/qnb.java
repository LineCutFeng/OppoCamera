package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkFeature.kt */
/* loaded from: classes5.dex */
public abstract class qnb {

    /* renamed from: a  reason: collision with root package name */
    public final s9e f9071a;

    public qnb(SuperTextView.b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "onDeepLinkItemClickListener");
        this.f9071a = aVar;
    }

    public abstract void a();

    public abstract boolean b(String str);

    public abstract LinkType c();

    public abstract ArrayList d(Context context, String str);

    public abstract void e(Context context, View view, String str, int i);
}
