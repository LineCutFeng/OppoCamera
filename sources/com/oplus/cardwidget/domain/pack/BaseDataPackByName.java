package com.oplus.cardwidget.domain.pack;

import android.os.Bundle;
import com.oplus.aiunit.vision.aco;
import com.oplus.aiunit.vision.q25;
import com.oplus.aiunit.vision.yn;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/oplus/cardwidget/domain/pack/BaseDataPackByName;", "Lcom/oplus/cardwidget/domain/pack/BaseDataPack;", "", "widgetCode", "", "dslData", "", "forceUpdate", "Landroid/os/Bundle;", "onProcess", "Lcom/oplus/aiunit/vision/q25;", "coder", "onPack", "<init>", "()V", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes7.dex */
public abstract class BaseDataPackByName extends BaseDataPack {
    public abstract String onPack(q25 q25, String str);

    @Override // com.oplus.cardwidget.domain.pack.BaseDataPack
    public boolean onPack(q25 q25) {
        Intrinsics.checkNotNullParameter(q25, "coder");
        return true;
    }

    @Override // com.oplus.cardwidget.domain.pack.BaseDataPack
    public Bundle onProcess(String str, byte[] bArr, boolean z) {
        Pair<String, Integer> pair;
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(bArr, "dslData");
        q25 q25 = new q25(bArr);
        String onPack = onPack(q25, str);
        byte[] a2 = q25.a();
        aco dataCompress = getDataCompress();
        if (dataCompress == null) {
            pair = null;
        } else {
            pair = dataCompress.a(new String(a2, Charsets.UTF_8));
        }
        if (pair == null) {
            pair = new Pair<>("", 0);
        }
        Bundle a3 = yn.a("name", onPack);
        a3.putString("data", pair.getFirst());
        a3.putInt(BaseDataPack.KEY_DATA_COMPRESS, pair.getSecond().intValue());
        a3.putBoolean(BaseDataPack.KEY_FORCE_CHANGE_UI, z);
        a3.putString("widget_code", str);
        a3.putLong("version", getCardVersion());
        return a3;
    }
}
