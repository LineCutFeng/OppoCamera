package com.oplus.tbluniformeditor.plugins.portraitblur.node;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.nja;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import kotlin.Metadata;

/* compiled from: INode.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/INode;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/nja;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "nodeSource", "param", "", "init", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;Ljava/lang/Object;)Z", "process", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "inputType", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface INode<T> extends nja {
    SourceType getInputType();

    boolean init(INodeSource iNodeSource, T t);

    boolean process(INodeSource iNodeSource, T t);

    @Override // com.oplus.aiunit.vision.nja
    /* synthetic */ void recycle();
}
