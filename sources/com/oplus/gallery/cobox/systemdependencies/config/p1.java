package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.vq4;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.y61;
import com.oplus.aiunit.vision.y8b;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.zl2;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class p1 extends Lambda implements Function0<String> {
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p1(c cVar) {
        super(0);
        this.this$0 = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str = CollectionsKt___CollectionsKt.joinToString$default(this.this$0.g.b(), null, null, null, 0, null, null, 63, null);
        szk i = this.this$0.g.i();
        y61 h = this.this$0.g.h();
        y61 f = this.this$0.g.f();
        c.r rVar = this.this$0.g;
        boolean booleanValue = ((Boolean) rVar.e.getValue(rVar, c.r.k[2])).booleanValue();
        Configs.PresentationView e = this.this$0.g.e();
        CoBoxView e2 = this.this$0.h.e();
        tii c = this.this$0.h.c();
        float c2 = this.this$0.i.c();
        float d = this.this$0.i.d();
        float b = this.this$0.i.b();
        wj4 a2 = this.this$0.i.a();
        PlaybackOrder b2 = this.this$0.j.b();
        PlaybackState c3 = this.this$0.j.c();
        int count = this.this$0.k.d.getCount();
        String a3 = vq4.a(this.this$0.k.d);
        String a4 = vq4.a(this.this$0.k.e);
        String a5 = vq4.a(this.this$0.k.f);
        String a6 = vq4.a(this.this$0.k.g);
        int b3 = this.this$0.l.m().b();
        int a7 = this.this$0.l.m().a();
        int l = this.this$0.l.l();
        int c4 = this.this$0.l.c();
        Configs.AudioChannelLayout b4 = this.this$0.l.b();
        Configs.AudioBitDepth a8 = this.this$0.l.a();
        int b5 = this.this$0.l.h().b();
        int a9 = this.this$0.l.h().a();
        int byteSize = this.this$0.l.i().getByteSize();
        int byteSize2 = this.this$0.l.g().getByteSize();
        StringBuilder sb = new StringBuilder("\n            CoBox Configs:\n            ------------------------------\n            solutions:\n                solution directories : [");
        sb.append(str);
        sb.append("]\n                current solution     : ");
        sb.append(i);
        sb.append("\n                current aspect ratio : ");
        sb.append(h);
        sb.append("\n                except aspect ratio  : ");
        sb.append(f);
        sb.append("\n                detail view enabled  : ");
        sb.append(booleanValue);
        sb.append("\n                presentation view    : ");
        sb.append(e);
        sb.append("\n            preview:\n                sink                 : ");
        sb.append(e2);
        sb.append("\n                preview area         : ");
        sb.append(c);
        sb.append("\n            layout:\n                out bound inset      : ");
        zl2.a(sb, c2, " px\n                inner bound spacing  : ", d, " px\n                corner radius        : ");
        sb.append(b);
        sb.append(" px\n                background color     : ");
        sb.append(a2);
        sb.append("\n            playback:\n                order                : ");
        sb.append(b2);
        sb.append("\n                playback state       : ");
        sb.append(c3);
        sb.append("\n            asset states:\n                asset count          : ");
        y8b.a(sb, count, "\n                angles               : [", a3, "]\n                mirror states        : [");
        ydo.a(sb, a4, "]\n                watermark states     : [", a5, "]\n                mute states          : [");
        q2o.a(sb, a6, "]\n            export:\n                video resolution         : ", b3, "x");
        u61.b(sb, a7, "\n                video frame rate         : ", l, " fps\n                audio sample rate        : ");
        sb.append(c4);
        sb.append(" Hz\n                audio channels           : ");
        sb.append(b4);
        sb.append("\n                audio bits depth         : ");
        sb.append(a8);
        sb.append("\n                image resolution         : ");
        sb.append(b5);
        sb.append("x");
        u61.b(sb, a9, "\n                image sdr px_format      : ", byteSize, " bit\n                image gainmap px_format  : ");
        sb.append(byteSize2);
        sb.append(" bit\n        ");
        return StringsKt.trimIndent(sb.toString());
    }
}
