package com.coui.appcompat.springchain.api;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;

/* compiled from: ISpringUpdateListener.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/coui/appcompat/springchain/api/ISpringUpdateListener;", "", "onUpdate", "", "index", "", "translation", "", MasterWatermarkJsonReader.BitmapChild.DIRECTION, MapController.ITEM_LAYER_TAG, "Lcom/coui/appcompat/springchain/api/IChainItem;", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ISpringUpdateListener {
    void onUpdate(int i, float f, int i2, IChainItem iChainItem);
}
