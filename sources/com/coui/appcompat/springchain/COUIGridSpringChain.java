package com.coui.appcompat.springchain;

import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.springchain.api.IChainItem;
import com.coui.appcompat.springchain.api.ISpringUpdateListener;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.lbd;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.zqk;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUIGridSpringChain.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 g2\u00020\u0001:\u0004ghijBk\u0012\b\b\u0002\u0010[\u001a\u00020\n\u0012\b\b\u0002\u0010\\\u001a\u00020\n\u0012\b\b\u0002\u0010]\u001a\u00020\n\u0012\b\b\u0002\u0010^\u001a\u00020\n\u0012\b\b\u0002\u0010_\u001a\u00020\n\u0012\b\b\u0002\u0010`\u001a\u00020\n\u0012\b\b\u0002\u0010a\u001a\u00020\n\u0012\b\b\u0002\u0010b\u001a\u00020\n\u0012\b\b\u0002\u0010c\u001a\u00020\n\u0012\b\b\u0002\u0010d\u001a\u00020\n¢\u0006\u0004\be\u0010fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\nJ\u0016\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\nJ\u0006\u0010\u001f\u001a\u00020\fJ\u0006\u0010 \u001a\u00020\fJ\u0006\u0010!\u001a\u00020\u0004J\u0016\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nJ\u001e\u0010)\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010(\u001a\u00020'J\u000e\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020'J\u001e\u0010,\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010-\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0010\u0010.\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002J\u0018\u00101\u001a\u00020'2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0002J\u0010\u00102\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u00103\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\nH\u0002J \u00104\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\nH\u0002J \u00105\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\nH\u0002J \u00108\u001a\u00020'2\u0006\u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002J \u00109\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nH\u0002J \u0010;\u001a\u00020\f2\u0006\u00106\u001a\u00020\n2\u0006\u0010:\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nH\u0002R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0016\u0010C\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0016\u0010D\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010AR$\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160E0E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010PR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010T\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010=R\u0016\u0010U\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010=R\u0016\u0010V\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010=R\u0016\u0010W\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010=R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0016\u0010Y\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010=R\u0016\u0010Z\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010=¨\u0006k"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChain;", "", "Lcom/coui/appcompat/springchain/api/ISpringUpdateListener;", "springUpdateListener", "", "setSpringUpdateListener", "releaseSpringAndLoc", "Lcom/coui/appcompat/springchain/COUISpringChain;", "getSpringChainX", "getSpringChainY", "", "index", "", "value", "setCurrentSpringY", "getCurrentSpringY", "setCurrentSpringX", "getCurrentSpringX", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "setTranCalculator", "Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "transCalculator", "Lcom/coui/appcompat/springchain/api/IChainItem;", "gridSpringItem", "addItem", "clearAllItems", "isSpringSystemRunning", "startRebound", "releaseSpring", "releaseSpringComplete", MapBundleKey.MapObjKey.OBJ_DIR, "getLastTranslationX", "getLastTranslationY", "resetTranslation", "distance", "updateMoveTranslation", "", "tension", "friction", "", "isUpdateX", "updateSpringChainConfig", "enableAutoAcc", "setEnableAutoAcc", "springUpdateTranslation", "isPortrait", "getCurrentMaxSize", "x", "y", "checkItemsCount", "removeItem", "updateSpringChain", "updateSpring", "getTranslation", "calIndex", "currentCalIndex", "skipCumulativeCalculate", "calculateTranslation", "delta", "getTrans", "xDirection", "I", "yDirection", "", "curSpringYArray", "[F", "curSpringXArray", "lastSpringYArray", "lastSpringXArray", "", "allItems", "Ljava/util/List;", "backToTopTC", "Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "backToBottomTC", "backToLeftTC", "backToRightTC", "Lcom/oplus/aiunit/vision/u4l;", "springSystem", "Lcom/oplus/aiunit/vision/u4l;", "Z", "springChainX", "Lcom/coui/appcompat/springchain/COUISpringChain;", "springChainY", "currentMaxX", "currentMaxY", "maxXSize", "maxYSize", "Lcom/coui/appcompat/springchain/api/ISpringUpdateListener;", "lastReboundDirection", "lastMoveDirection", "yAxisMainTension", "yAxisMainFriction", "yAxisAttachmentTension", "yAxisAttachmentFriction", "xAxisMainTension", "xAxisMainFriction", "xAxisAttachmentTension", "xAxisAttachmentFriction", "maxX", "maxY", "<init>", "(IIIIIIIIII)V", "Companion", "DefaultTransCalculator", "GridSpringListener", "TransCalculator", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCOUIGridSpringChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIGridSpringChain.kt\ncom/coui/appcompat/springchain/COUIGridSpringChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,664:1\n1#2:665\n*E\n"})
/* loaded from: classes5.dex */
public final class COUIGridSpringChain {
    public static final int ATTACHMENT_FRICTION = 10;
    public static final int ATTACHMENT_TENSION = 150;
    public static final int BACK_TO_BOTTOM = 2;
    public static final int BACK_TO_LEFT = 3;
    public static final int BACK_TO_RIGHT = 4;
    public static final int BACK_TO_TOP = 1;
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG = true;
    public static final int MAIN_FRICTION = 10;
    public static final int MAIN_TENSION = 150;
    public static final int MAX_X = 50;
    public static final int MAX_Y = 50;
    public static final String TAG = "COUIGridSpringChain";
    private List<List<IChainItem>> allItems;
    private TransCalculator backToBottomTC;
    private TransCalculator backToLeftTC;
    private TransCalculator backToRightTC;
    private TransCalculator backToTopTC;
    private float[] curSpringXArray;
    private float[] curSpringYArray;
    private int currentMaxX;
    private int currentMaxY;
    private boolean enableAutoAcc;
    private int lastMoveDirection;
    private int lastReboundDirection;
    private float[] lastSpringXArray;
    private float[] lastSpringYArray;
    private int maxXSize;
    private int maxYSize;
    private COUISpringChain springChainX;
    private COUISpringChain springChainY;
    private u4l springSystem;
    private ISpringUpdateListener springUpdateListener;
    private int xDirection;
    private int yDirection;

    /* compiled from: COUIGridSpringChain.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChain$Companion;", "", "()V", "ATTACHMENT_FRICTION", "", "ATTACHMENT_TENSION", "BACK_TO_BOTTOM", "BACK_TO_LEFT", "BACK_TO_RIGHT", "BACK_TO_TOP", "DEBUG", "", "MAIN_FRICTION", "MAIN_TENSION", "MAX_X", "MAX_Y", "TAG", "", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: COUIGridSpringChain.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChain$DefaultTransCalculator;", "Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "()V", "getTrans", "", "index", "", "distance", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultTransCalculator implements TransCalculator {
        @Override // com.coui.appcompat.springchain.COUIGridSpringChain.TransCalculator
        public float getTrans(int i, float f, int i2) {
            return f * 0.1f;
        }
    }

    /* compiled from: COUIGridSpringChain.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChain$GridSpringListener;", "Lcom/oplus/aiunit/vision/zqk;", "Lcom/oplus/aiunit/vision/f4l;", "spring", "", "onSpringUpdate", "", "index", "I", "getIndex", "()I", "setIndex", "(I)V", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "getDirection", "setDirection", "<init>", "(Lcom/coui/appcompat/springchain/COUIGridSpringChain;II)V", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes5.dex */
    public final class GridSpringListener extends zqk {
        private int direction;
        private int index;

        public GridSpringListener(int i, int i2) {
            this.index = i;
            this.direction = i2;
        }

        public final int getDirection() {
            return this.direction;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.oplus.aiunit.vision.zqk, com.oplus.aiunit.vision.t4l
        public void onSpringUpdate(f4l f4l) {
            Intrinsics.checkNotNullParameter(f4l, "spring");
            if (COUIGridSpringChain.this.yDirection != -1 && COUIGridSpringChain.this.isPortrait(this.direction)) {
                COUIGridSpringChain cOUIGridSpringChain = COUIGridSpringChain.this;
                cOUIGridSpringChain.springUpdateTranslation(this.index, (float) f4l.c.f3991a, cOUIGridSpringChain.yDirection);
            } else if (COUIGridSpringChain.this.xDirection != -1 && !COUIGridSpringChain.this.isPortrait(this.direction)) {
                COUIGridSpringChain cOUIGridSpringChain2 = COUIGridSpringChain.this;
                cOUIGridSpringChain2.springUpdateTranslation(this.index, (float) f4l.c.f3991a, cOUIGridSpringChain2.xDirection);
            }
        }

        public final void setDirection(int i) {
            this.direction = i;
        }

        public final void setIndex(int i) {
            this.index = i;
        }
    }

    /* compiled from: COUIGridSpringChain.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "", "getTrans", "", "index", "", "distance", MasterWatermarkJsonReader.BitmapChild.DIRECTION, "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface TransCalculator {
        float getTrans(int i, float f, int i2);
    }

    public COUIGridSpringChain() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, null);
    }

    private final float calculateTranslation(int i, float f, int i2) {
        int i3;
        if (i2 == 4) {
            i3 = this.currentMaxX - i;
        } else {
            i3 = i;
        }
        if (i2 == 2) {
            i3 = this.currentMaxY - i;
        }
        if (!this.enableAutoAcc) {
            return getTrans(i3, f, i2);
        }
        float f2 = 0.0f;
        if (i3 < 0) {
            return 0.0f;
        }
        int i4 = 0;
        while (true) {
            if (!skipCumulativeCalculate(i4, i3, i2)) {
                f2 += getTrans(i4, f, i2);
            }
            if (i4 == i3) {
                return f2;
            }
            i4++;
        }
    }

    private final boolean checkItemsCount(int i, int i2) {
        if (this.allItems.size() <= i || this.allItems.get(i).size() <= i2) {
            return false;
        }
        return true;
    }

    private final int getCurrentMaxSize(int i) {
        if (isPortrait(i)) {
            return this.currentMaxY;
        }
        return this.currentMaxX;
    }

    private final float getTrans(int i, float f, int i2) {
        float trans;
        if (i2 == 1) {
            TransCalculator transCalculator = this.backToTopTC;
            if (transCalculator == null) {
                return 0.0f;
            }
            trans = transCalculator.getTrans(i, f, i2);
        } else if (i2 == 2) {
            TransCalculator transCalculator2 = this.backToBottomTC;
            if (transCalculator2 == null) {
                return 0.0f;
            }
            trans = transCalculator2.getTrans(i, f, i2);
        } else if (i2 == 3) {
            TransCalculator transCalculator3 = this.backToLeftTC;
            if (transCalculator3 == null) {
                return 0.0f;
            }
            trans = transCalculator3.getTrans(i, f, i2);
        } else if (i2 != 4) {
            Log.e(TAG, "getDelta: error direction=" + i2);
            return 0.0f;
        } else {
            TransCalculator transCalculator4 = this.backToRightTC;
            if (transCalculator4 == null) {
                return 0.0f;
            }
            trans = transCalculator4.getTrans(i, f, i2);
        }
        return trans;
    }

    private final float getTranslation(float f, IChainItem iChainItem, int i) {
        int i2;
        int i3;
        int i4;
        if (i != 1) {
            if (i == 2) {
                i4 = iChainItem.getItemHeight();
                i3 = iChainItem.getItemY();
            } else if (i == 3) {
                i2 = iChainItem.getItemX();
            } else if (i != 4) {
                i2 = 0;
            } else {
                i4 = iChainItem.getItemWidth();
                i3 = iChainItem.getItemX();
            }
            i2 = (i3 + i4) - 1;
        } else {
            i2 = iChainItem.getItemY();
        }
        return calculateTranslation(i2, f, i);
    }

    /* access modifiers changed from: private */
    public final boolean isPortrait(int i) {
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        throw new IllegalArgumentException(bic.a("isPortrait: wrong dir=", i));
    }

    private final void removeItem(IChainItem iChainItem) {
        boolean z;
        boolean z2;
        int itemX = iChainItem.getItemX();
        int itemY = iChainItem.getItemY();
        int itemWidth = iChainItem.getItemWidth() + itemX;
        int itemHeight = iChainItem.getItemHeight() + itemY;
        if (itemWidth > this.currentMaxX || itemHeight > this.currentMaxY) {
            Log.e(TAG, "can not remove a item that over gridSpringChain size");
            return;
        }
        while (itemY < itemHeight) {
            for (int i = itemX; i < itemWidth; i++) {
                if (checkItemsCount(itemY, i)) {
                    this.allItems.get(itemY).set(i, null);
                }
            }
            itemY++;
        }
        if (itemWidth == this.currentMaxX) {
            z = true;
        } else {
            z = false;
        }
        if (itemHeight == this.currentMaxY) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            while (z && this.currentMaxX > 0) {
                int i2 = this.currentMaxY;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (checkItemsCount(i3, this.currentMaxX - 1) && this.allItems.get(i3).get(this.currentMaxX - 1) != null) {
                        z = false;
                        break;
                    }
                    i3++;
                }
                if (z) {
                    this.currentMaxX--;
                }
            }
        }
        if (z2) {
            while (z2 && this.currentMaxY > 0) {
                int i4 = this.currentMaxX;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        break;
                    }
                    if (checkItemsCount(this.currentMaxY - 1, i5) && this.allItems.get(this.currentMaxY - 1).get(i5) != null) {
                        z2 = false;
                        break;
                    }
                    i5++;
                }
                if (z2) {
                    this.currentMaxY--;
                }
            }
        }
    }

    private final boolean skipCumulativeCalculate(int i, int i2, int i3) {
        if (i != i2) {
            if (isPortrait(i3)) {
                if (i3 == 2) {
                    i = this.currentMaxY - i;
                }
                int i4 = this.currentMaxX;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (checkItemsCount(i, i5) && this.allItems.get(i).get(i5) != null) {
                        IChainItem iChainItem = this.allItems.get(i).get(i5);
                        Intrinsics.checkNotNull(iChainItem);
                        if (iChainItem.getSkipSpringChainCalc()) {
                            return true;
                        }
                    }
                }
            } else {
                if (i3 == 4) {
                    i = this.currentMaxX - i;
                }
                int i6 = this.currentMaxY;
                for (int i7 = 0; i7 < i6; i7++) {
                    if (checkItemsCount(i7, i) && this.allItems.get(i7).get(i) != null) {
                        IChainItem iChainItem2 = this.allItems.get(i7).get(i);
                        Intrinsics.checkNotNull(iChainItem2);
                        if (iChainItem2.getSkipSpringChainCalc()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final void updateSpring(float f, IChainItem iChainItem, int i) {
        float translation = getTranslation(f, iChainItem, i);
        if (isPortrait(i)) {
            int itemY = iChainItem.getItemY();
            float[] fArr = this.curSpringYArray;
            float f2 = translation + this.lastSpringYArray[itemY];
            fArr[itemY] = f2;
            iChainItem.updateSpringY(f2);
            return;
        }
        int itemX = iChainItem.getItemX();
        float[] fArr2 = this.curSpringXArray;
        float f3 = translation + this.lastSpringXArray[itemX];
        fArr2[itemX] = f3;
        iChainItem.updateSpringX(f3);
    }

    private final void updateSpringChain(int i) {
        COUISpringChain cOUISpringChain;
        if (isPortrait(i)) {
            cOUISpringChain = this.springChainY;
        } else {
            cOUISpringChain = this.springChainX;
        }
        int currentMaxSize = getCurrentMaxSize(i);
        for (int size = cOUISpringChain.getAllSprings().size(); size < currentMaxSize; size++) {
            cOUISpringChain.addSpring(new GridSpringListener(size, i));
        }
    }

    public final void addItem(IChainItem iChainItem) {
        IChainItem iChainItem2;
        Intrinsics.checkNotNullParameter(iChainItem, "gridSpringItem");
        int itemX = iChainItem.getItemX();
        int itemY = iChainItem.getItemY();
        int itemWidth = iChainItem.getItemWidth() + itemX;
        int itemHeight = iChainItem.getItemHeight() + itemY;
        if (itemHeight > this.maxYSize || itemWidth > this.maxXSize) {
            Log.d(TAG, "can not addItem for the gridSpringChain is full");
            return;
        }
        for (int i = itemY; i < itemHeight; i++) {
            for (int i2 = itemX; i2 < itemWidth; i2++) {
                if (checkItemsCount(i, i2) && (iChainItem2 = this.allItems.get(i).get(i2)) != null) {
                    removeItem(iChainItem2);
                }
            }
        }
        while (itemY < itemHeight) {
            for (int i3 = itemX; i3 < itemWidth; i3++) {
                while (this.allItems.size() <= itemY) {
                    this.allItems.add(new ArrayList());
                }
                while (this.allItems.get(itemY).size() <= i3) {
                    this.allItems.get(itemY).add(null);
                }
                this.allItems.get(itemY).set(i3, iChainItem);
            }
            itemY++;
        }
        if (itemWidth > this.currentMaxX) {
            this.currentMaxX = itemWidth;
        }
        if (itemHeight > this.currentMaxY) {
            this.currentMaxY = itemHeight;
        }
    }

    public final void clearAllItems() {
        IChainItem iChainItem;
        int i = this.currentMaxY;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.currentMaxX;
            for (int i4 = 0; i4 < i3; i4++) {
                if (checkItemsCount(i2, i4) && (iChainItem = this.allItems.get(i2).get(i4)) != null) {
                    removeItem(iChainItem);
                }
            }
        }
        this.currentMaxX = 0;
        this.currentMaxY = 0;
    }

    public final float getCurrentSpringX(int i) {
        if (i <= -1) {
            return -1.0f;
        }
        float[] fArr = this.curSpringXArray;
        if (i < fArr.length) {
            return fArr[i];
        }
        return -1.0f;
    }

    public final float getCurrentSpringY(int i) {
        if (i <= -1) {
            return -1.0f;
        }
        float[] fArr = this.curSpringYArray;
        if (i < fArr.length) {
            return fArr[i];
        }
        return -1.0f;
    }

    public final float getLastTranslationX() {
        if (this.lastReboundDirection == 4) {
            return this.lastSpringXArray[this.currentMaxX - 1];
        }
        return this.lastSpringXArray[0];
    }

    public final float getLastTranslationY() {
        if (this.lastReboundDirection == 2) {
            return this.lastSpringYArray[this.currentMaxY - 1];
        }
        return this.lastSpringYArray[0];
    }

    public final COUISpringChain getSpringChainX() {
        return this.springChainX;
    }

    public final COUISpringChain getSpringChainY() {
        return this.springChainY;
    }

    public final int isSpringSystemRunning() {
        if (!this.springSystem.e) {
            return this.lastReboundDirection;
        }
        return 0;
    }

    public final void releaseSpring() {
        for (f4l f4l : this.springChainY.getAllSprings()) {
            f4l.d(f4l.c.f3991a, true);
            f4l.c();
        }
        this.yDirection = -1;
        for (f4l f4l2 : this.springChainX.getAllSprings()) {
            f4l2.d(f4l2.c.f3991a, true);
            f4l2.c();
        }
        this.xDirection = -1;
    }

    public final void releaseSpringAndLoc() {
        releaseSpringComplete();
        resetTranslation();
    }

    public final void releaseSpringComplete() {
        for (f4l f4l : this.springChainY.getAllSprings()) {
            f4l.d(0.0d, true);
            f4l.c();
        }
        this.yDirection = -1;
        for (f4l f4l2 : this.springChainX.getAllSprings()) {
            f4l2.d(0.0d, true);
            f4l2.c();
        }
        this.xDirection = -1;
    }

    public final void resetTranslation() {
        Arrays.fill(this.lastSpringXArray, 0.0f);
        Arrays.fill(this.lastSpringYArray, 0.0f);
        updateMoveTranslation(0.0f, 1);
        updateMoveTranslation(0.0f, 3);
    }

    public final void setCurrentSpringX(int i, float f) {
        if (i > -1) {
            float[] fArr = this.curSpringXArray;
            if (i < fArr.length) {
                fArr[i] = f;
            }
        }
    }

    public final void setCurrentSpringY(int i, float f) {
        if (i > -1) {
            float[] fArr = this.curSpringYArray;
            if (i < fArr.length) {
                fArr[i] = f;
            }
        }
    }

    public final void setEnableAutoAcc(boolean z) {
        this.enableAutoAcc = z;
    }

    public final void setSpringUpdateListener(ISpringUpdateListener iSpringUpdateListener) {
        Intrinsics.checkNotNullParameter(iSpringUpdateListener, "springUpdateListener");
        this.springUpdateListener = iSpringUpdateListener;
    }

    public final void setTranCalculator(int i) {
        if (i == 1) {
            this.backToTopTC = new DefaultTransCalculator();
        } else if (i == 2) {
            this.backToBottomTC = new DefaultTransCalculator();
        } else if (i == 3) {
            this.backToLeftTC = new DefaultTransCalculator();
        } else if (i != 4) {
            Log.e(TAG, "the direction is not illegal!");
        } else {
            this.backToRightTC = new DefaultTransCalculator();
        }
    }

    public final void springUpdateTranslation(int i, float f, int i2) {
        IChainItem iChainItem;
        IChainItem iChainItem2;
        IChainItem iChainItem3;
        IChainItem iChainItem4;
        int i3 = 0;
        if (isPortrait(i2)) {
            if (i2 == 2) {
                while (i3 < this.currentMaxX) {
                    if (checkItemsCount(i, i3) && (iChainItem4 = this.allItems.get(i).get(i3)) != null) {
                        if ((iChainItem4.getItemHeight() + iChainItem4.getItemY()) - 1 == i && iChainItem4.getItemX() == i3) {
                            iChainItem4.updateSpringY(f);
                            ISpringUpdateListener iSpringUpdateListener = this.springUpdateListener;
                            if (iSpringUpdateListener != null) {
                                iSpringUpdateListener.onUpdate(i, f, i2, iChainItem4);
                            }
                        }
                    }
                    i3++;
                }
            } else {
                while (i3 < this.currentMaxX) {
                    if (checkItemsCount(i, i3) && (iChainItem3 = this.allItems.get(i).get(i3)) != null && iChainItem3.getItemY() == i && iChainItem3.getItemX() == i3) {
                        iChainItem3.updateSpringY(f);
                        ISpringUpdateListener iSpringUpdateListener2 = this.springUpdateListener;
                        if (iSpringUpdateListener2 != null) {
                            iSpringUpdateListener2.onUpdate(i, f, i2, iChainItem3);
                        }
                    }
                    i3++;
                }
            }
            this.curSpringYArray[i] = f;
            this.lastSpringYArray[i] = f;
            return;
        }
        if (i2 == 4) {
            while (i3 < this.currentMaxY) {
                if (checkItemsCount(i3, i) && (iChainItem2 = this.allItems.get(i3).get(i)) != null && iChainItem2.getItemY() == i3) {
                    if ((iChainItem2.getItemWidth() + iChainItem2.getItemX()) - 1 == i) {
                        iChainItem2.updateSpringX(f);
                    }
                }
                i3++;
            }
        } else {
            while (i3 < this.currentMaxY) {
                if (checkItemsCount(i3, i) && (iChainItem = this.allItems.get(i3).get(i)) != null && iChainItem.getItemY() == i3 && iChainItem.getItemX() == i) {
                    iChainItem.updateSpringX(f);
                }
                i3++;
            }
        }
        this.curSpringXArray[i] = f;
        this.lastSpringXArray[i] = f;
    }

    public final void startRebound(int i) {
        COUISpringChain cOUISpringChain;
        int i2;
        float[] fArr;
        if (i != 0) {
            this.lastReboundDirection = i;
        } else {
            i = this.lastReboundDirection;
            if (i == 0) {
                return;
            }
        }
        boolean isPortrait = isPortrait(i);
        updateSpringChain(4);
        updateSpringChain(2);
        if (isPortrait) {
            cOUISpringChain = this.springChainY;
        } else {
            cOUISpringChain = this.springChainX;
        }
        if (isPortrait) {
            i2 = this.currentMaxY;
        } else {
            i2 = this.currentMaxX;
        }
        if (isPortrait) {
            fArr = this.curSpringYArray;
        } else {
            fArr = this.curSpringXArray;
        }
        if (isPortrait) {
            this.yDirection = i;
        } else {
            this.xDirection = i;
        }
        List<f4l> allSprings = cOUISpringChain.getAllSprings();
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            f4l f4l = allSprings.get(i4);
            double d = (double) fArr[i4];
            if ((d >= 0.0d || i4 == i2 - 1) && i3 == -1) {
                i3 = i4;
            }
            f4l.d(d, false);
            f4l.a aVar = f4l.c;
            if (0.0d != aVar.b) {
                aVar.b = 0.0d;
                f4l.l.a(f4l.b);
            }
        }
        if (i3 == -1) {
            Log.d(TAG, "startRebound failed : chain is empty");
            return;
        }
        Log.d(TAG, "startRebound : ctrIndex=:" + i3 + " ,endValue=:0.0");
        cOUISpringChain.setControlSpringIndex(i3).getControlSpring().e(0.0d);
    }

    public final void updateMoveTranslation(float f, int i) {
        IChainItem iChainItem;
        if (i != 0) {
            this.lastMoveDirection = i;
        } else {
            i = this.lastMoveDirection;
        }
        updateSpringChain(4);
        updateSpringChain(2);
        if (isPortrait(i)) {
            this.yDirection = i;
        } else {
            this.xDirection = i;
        }
        int i2 = this.currentMaxY;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.currentMaxX;
            for (int i5 = 0; i5 < i4; i5++) {
                if (checkItemsCount(i3, i5) && (iChainItem = this.allItems.get(i3).get(i5)) != null && iChainItem.getItemY() == i3 && iChainItem.getItemX() == i5) {
                    updateSpring(f, iChainItem, i);
                }
            }
        }
    }

    public final void updateSpringChainConfig(double d, double d2, boolean z) {
        COUISpringChain cOUISpringChain;
        if (z) {
            cOUISpringChain = this.springChainX;
        } else {
            cOUISpringChain = this.springChainY;
        }
        cOUISpringChain.getMainSpringConfig().b = lbd.g(d);
        cOUISpringChain.getMainSpringConfig().f4917a = lbd.d(d2);
        cOUISpringChain.getAttachmentSpringConfig().b = lbd.g(d);
        cOUISpringChain.getAttachmentSpringConfig().b = lbd.g(d2);
    }

    public COUIGridSpringChain(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.xDirection = -1;
        this.yDirection = -1;
        this.curSpringYArray = new float[i10];
        this.curSpringXArray = new float[i9];
        this.lastSpringYArray = new float[i10];
        this.lastSpringXArray = new float[i9];
        this.allItems = new ArrayList();
        u4l e = u4l.e();
        Intrinsics.checkNotNullExpressionValue(e, "create()");
        this.springSystem = e;
        this.enableAutoAcc = true;
        COUISpringChain create = COUISpringChain.create(e, i5, i6, i7, i8);
        Intrinsics.checkNotNullExpressionValue(create, "create(\n        springSy…sAttachmentFriction\n    )");
        this.springChainX = create;
        COUISpringChain create2 = COUISpringChain.create(this.springSystem, i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(create2, "create(\n        springSy…sAttachmentFriction\n    )");
        this.springChainY = create2;
        this.maxXSize = i9;
        this.maxYSize = i10;
        this.lastMoveDirection = 2;
    }

    public final void setTranCalculator(TransCalculator transCalculator, int i) {
        Intrinsics.checkNotNullParameter(transCalculator, "transCalculator");
        if (i == 1) {
            this.backToTopTC = transCalculator;
        } else if (i == 2) {
            this.backToBottomTC = transCalculator;
        } else if (i == 3) {
            this.backToLeftTC = transCalculator;
        } else if (i != 4) {
            Log.e(TAG, "the direction is not illegal!");
        } else {
            this.backToRightTC = transCalculator;
        }
    }

    public final void releaseSpring(int i) {
        if (isPortrait(i)) {
            for (f4l f4l : this.springChainY.getAllSprings()) {
                f4l.d(f4l.c.f3991a, true);
                f4l.c();
            }
            this.yDirection = -1;
            return;
        }
        for (f4l f4l2 : this.springChainX.getAllSprings()) {
            f4l2.d(f4l2.c.f3991a, true);
            f4l2.c();
        }
        this.xDirection = -1;
    }

    public /* synthetic */ COUIGridSpringChain(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 150 : i, (i11 & 2) != 0 ? 10 : i2, (i11 & 4) != 0 ? 150 : i3, (i11 & 8) != 0 ? 10 : i4, (i11 & 16) != 0 ? 150 : i5, (i11 & 32) != 0 ? 10 : i6, (i11 & 64) != 0 ? 150 : i7, (i11 & 128) != 0 ? 10 : i8, (i11 & 256) != 0 ? 50 : i9, (i11 & 512) != 0 ? 50 : i10);
    }
}
