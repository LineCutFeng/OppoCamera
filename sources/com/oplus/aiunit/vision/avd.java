package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrSemanticEngineProxy.kt */
/* loaded from: classes7.dex */
public final class avd {
    public static final Lazy<avd> f = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public aga f2109a;
    public pma b;
    public float c = 1.0f;
    public final c d = new c();
    public final b e = new b();

    /* compiled from: OcrSemanticEngineProxy.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<avd> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final avd invoke() {
            return new avd();
        }
    }

    /* compiled from: OcrSemanticEngineProxy.kt */
    /* loaded from: classes7.dex */
    public static final class b implements s9a {
        @Override // com.oplus.aiunit.vision.s9a
        public final void onError(int i, String str) {
            p8l p8l = q8l.c;
            yzb.h("OcrSemanticEngineProxy", "[initEngine] errorCode: " + i + ", msg: " + str);
            if (i == 300109) {
                zv7.b("[initEngine] errorCode: ", i, ", 初始化引擎失败", "OcrSemanticEngineProxy");
                p8l = j1b.c;
            } else if (i != 305001) {
                switch (i) {
                    case 300101:
                        zv7.b("[initEngine] errorCode: ", i, ", 模型路径异常或不存在", "OcrSemanticEngineProxy");
                        p8l = e3d.c;
                        break;
                    case 300102:
                        zv7.b("[initEngine] errorCode: ", i, ", 缓存路径异常或不存在", "OcrSemanticEngineProxy");
                        p8l = o83.c;
                        break;
                    default:
                        switch (i) {
                            case 302001:
                                zv7.b("[initEngine] errorCode: ", i, ", 模型文件打开失败", "OcrSemanticEngineProxy");
                                p8l = d3d.c;
                                break;
                            case 302002:
                                zv7.b("[initEngine] errorCode: ", i, ", 推理引擎未初始化", "OcrSemanticEngineProxy");
                                p8l = c1b.c;
                                break;
                            default:
                                switch (i) {
                                    case 302004:
                                        zv7.b("[initEngine] errorCode: ", i, ", 推理维度不一致", "OcrSemanticEngineProxy");
                                        p8l = b1b.c;
                                        break;
                                    case 302005:
                                        zv7.b("[initEngine] errorCode: ", i, ", BertTokenizer未初始化", "OcrSemanticEngineProxy");
                                        p8l = l12.c;
                                        break;
                                    case 302006:
                                        zv7.b("[initEngine] errorCode: ", i, ", 搜索关键字为空", "OcrSemanticEngineProxy");
                                        p8l = bai.c;
                                        break;
                                    case 302007:
                                        zv7.b("[initEngine] errorCode: ", i, ", 加载Image embedding失败", "OcrSemanticEngineProxy");
                                        p8l = ssb.c;
                                        break;
                                    case 302008:
                                        zv7.b("[initEngine] errorCode: ", i, ", 加载Text embedding失败", "OcrSemanticEngineProxy");
                                        p8l = ctb.c;
                                        break;
                                    case 302009:
                                        zv7.b("[initEngine] errorCode: ", i, ", 加载vocab失败", "OcrSemanticEngineProxy");
                                        p8l = dtb.c;
                                        break;
                                    case 302010:
                                        zv7.b("[initEngine] errorCode: ", i, ", image embedding未初始化", "OcrSemanticEngineProxy");
                                        p8l = msa.c;
                                        break;
                                    case 302011:
                                        zv7.b("[initEngine] errorCode: ", i, ", image id和image数量不一致", "OcrSemanticEngineProxy");
                                        p8l = csa.c;
                                        break;
                                    case 302012:
                                        zv7.b("[initEngine] errorCode: ", i, ", mnn推理异常", "OcrSemanticEngineProxy");
                                        p8l = d1d.c;
                                        break;
                                    case 302013:
                                        zv7.b("[initEngine] errorCode: ", i, ", opencv处理异常", "OcrSemanticEngineProxy");
                                        p8l = mde.c;
                                        break;
                                    case 302014:
                                        zv7.b("[initEngine] errorCode: ", i, ", embedding image op未被创建", "OcrSemanticEngineProxy");
                                        p8l = j67.c;
                                        break;
                                    default:
                                        switch (i) {
                                            case 303001:
                                                zv7.b("[initEngine] errorCode: ", i, ", 未初始化", "OcrSemanticEngineProxy");
                                                p8l = z3n.c;
                                                break;
                                            case 303002:
                                                zv7.b("[initEngine] errorCode: ", i, ", 参数错误", "OcrSemanticEngineProxy");
                                                p8l = zse.c;
                                                break;
                                            case 303003:
                                                zv7.b("[initEngine] errorCode: ", i, ", IDS数据返回空间不足", "OcrSemanticEngineProxy");
                                                p8l = dra.c;
                                                break;
                                            default:
                                                switch (i) {
                                                    case 304001:
                                                        zv7.b("[initEngine] errorCode: ", i, ", 打开image embedding file失败", "OcrSemanticEngineProxy");
                                                        p8l = ade.c;
                                                        break;
                                                    case 304002:
                                                        zv7.b("[initEngine] errorCode: ", i, ", 保存image embedding时失败", "OcrSemanticEngineProxy");
                                                        p8l = qbj.c;
                                                        break;
                                                    default:
                                                        zv7.b("[initEngine] errorCode: ", i, ", 其它错误", "OcrSemanticEngineProxy");
                                                        break;
                                                }
                                        }
                                }
                        }
                }
            } else {
                zv7.b("[initEngine] errorCode: ", i, ", 同步cache到file中时，filepath为空", "OcrSemanticEngineProxy");
                p8l = ju2.c;
            }
            Lazy<yjj> lazy = yjj.b;
            yjj a2 = yjj.b.a();
            q4j q4j = q4j.c;
            z8l z8l = z8l.c;
            if (str == null) {
                str = p8l.b;
            }
            a2.b(q4j, z8l, p8l, -1, str);
        }
    }

    /* compiled from: OcrSemanticEngineProxy.kt */
    /* loaded from: classes7.dex */
    public static final class c implements zma {
        @Override // com.oplus.aiunit.vision.zma
        public final void a(int i) {
            if (i == -1) {
                yzb.a("OcrSemanticEngineProxy", "[initEngine] state: " + i + ", 异常状态");
            } else if (i == 0) {
                yzb.a("OcrSemanticEngineProxy", "[initEngine] state: " + i + ", 停止状态");
            } else if (i == 1) {
                yzb.a("OcrSemanticEngineProxy", "[initEngine] state: " + i + ", 开始状态");
            } else if (i == 2) {
                yzb.a("OcrSemanticEngineProxy", "[initEngine] state: " + i + ", 释放状态");
            }
        }
    }

    public final float a() {
        boolean z;
        Float h;
        long currentTimeMillis = System.currentTimeMillis();
        float f2 = 1.0f;
        if (this.c == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aga aga = this.f2109a;
            if (!(aga == null || (h = aga.h()) == null)) {
                f2 = h.floatValue();
            }
            this.c = f2;
        }
        float f3 = this.c;
        String f4 = yzb.f(currentTimeMillis);
        yzb.a("OcrSemanticEngineProxy", "[getThreshold] embeddingThreshold: " + f3 + ", cost time: " + f4);
        return this.c;
    }
}
