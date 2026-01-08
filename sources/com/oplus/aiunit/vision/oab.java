package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.editing.sink.d;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IpuRecoverManager.kt */
@SourceDebugExtension({"SMAP\nIpuRecoverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1855#2,2:278\n1603#2,9:280\n1855#2:289\n1856#2:291\n1612#2:292\n1855#2,2:294\n1549#2:296\n1620#2,3:297\n2624#2,3:300\n1726#2,3:303\n1726#2,3:306\n1#3:290\n1#3:293\n*S KotlinDebug\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager\n*L\n118#1:278,2\n202#1:280,9\n202#1:289\n202#1:291\n202#1:292\n226#1:294,2\n233#1:296\n233#1:297,3\n235#1:300,3\n238#1:303,3\n254#1:306,3\n202#1:290\n*E\n"})
/* loaded from: classes10.dex */
public final class oab {

    /* renamed from: a  reason: collision with root package name */
    public EditingVM f7959a;
    public qlc b;
    public d c;
    public Uri d;
    public final Lazy e = LazyKt.lazy(a.INSTANCE);
    public Bitmap f;

    /* compiled from: IpuRecoverManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends kab>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.kab>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends kab> invoke() {
            return CollectionsKt.listOf((Object[]) new kab[]{new dz7(), new pjh()});
        }
    }

    public final List<kab> a() {
        return (List) this.e.getValue();
    }
}
