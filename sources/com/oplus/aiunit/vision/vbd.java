package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class vbd implements s9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wbd f11179a;

    public /* synthetic */ vbd(wbd wbd) {
        this.f11179a = wbd;
    }

    @Override // com.oplus.aiunit.vision.s9a
    public final void onError(int i, String str) {
        this.f11179a.getClass();
        p8l p8l = q8l.c;
        String str2 = "[initEngine] errorCode: " + i + ", msg: " + str;
        yzb.h("MultiModalEngineProxy", str2);
        if (i == 300109) {
            zv7.b("[initEngine] errorCode: ", i, ", 初始化引擎失败", "MultiModalEngineProxy");
            p8l = j1b.c;
        } else if (i != 305001) {
            switch (i) {
                case 300101:
                    zv7.b("[initEngine] errorCode: ", i, ", 模型路径异常或不存在", "MultiModalEngineProxy");
                    p8l = e3d.c;
                    break;
                case 300102:
                    zv7.b("[initEngine] errorCode: ", i, ", 缓存路径异常或不存在", "MultiModalEngineProxy");
                    p8l = o83.c;
                    break;
                default:
                    switch (i) {
                        case 302001:
                            zv7.b("[initEngine] errorCode: ", i, ", 模型文件打开失败", "MultiModalEngineProxy");
                            p8l = d3d.c;
                            break;
                        case 302002:
                            zv7.b("[initEngine] errorCode: ", i, ", 推理引擎未初始化", "MultiModalEngineProxy");
                            p8l = c1b.c;
                            break;
                        default:
                            switch (i) {
                                case 302004:
                                    zv7.b("[initEngine] errorCode: ", i, ", 推理维度不一致", "MultiModalEngineProxy");
                                    p8l = b1b.c;
                                    break;
                                case 302005:
                                    zv7.b("[initEngine] errorCode: ", i, ", BertTokenizer未初始化", "MultiModalEngineProxy");
                                    p8l = l12.c;
                                    break;
                                case 302006:
                                    zv7.b("[initEngine] errorCode: ", i, ", 搜索关键字为空", "MultiModalEngineProxy");
                                    p8l = bai.c;
                                    break;
                                case 302007:
                                    zv7.b("[initEngine] errorCode: ", i, ", 加载Image embedding失败", "MultiModalEngineProxy");
                                    p8l = ssb.c;
                                    break;
                                case 302008:
                                    zv7.b("[initEngine] errorCode: ", i, ", 加载Text embedding失败", "MultiModalEngineProxy");
                                    p8l = ctb.c;
                                    break;
                                case 302009:
                                    zv7.b("[initEngine] errorCode: ", i, ", 加载vocab失败", "MultiModalEngineProxy");
                                    p8l = dtb.c;
                                    break;
                                case 302010:
                                    zv7.b("[initEngine] errorCode: ", i, ", image embedding未初始化", "MultiModalEngineProxy");
                                    p8l = msa.c;
                                    break;
                                case 302011:
                                    zv7.b("[initEngine] errorCode: ", i, ", image id和image数量不一致", "MultiModalEngineProxy");
                                    p8l = csa.c;
                                    break;
                                case 302012:
                                    zv7.b("[initEngine] errorCode: ", i, ", mnn推理异常", "MultiModalEngineProxy");
                                    p8l = d1d.c;
                                    break;
                                case 302013:
                                    zv7.b("[initEngine] errorCode: ", i, ", opencv处理异常", "MultiModalEngineProxy");
                                    p8l = mde.c;
                                    break;
                                case 302014:
                                    zv7.b("[initEngine] errorCode: ", i, ", embedding image op未被创建", "MultiModalEngineProxy");
                                    p8l = j67.c;
                                    break;
                                default:
                                    switch (i) {
                                        case 303001:
                                            zv7.b("[initEngine] errorCode: ", i, ", 未初始化", "MultiModalEngineProxy");
                                            p8l = z3n.c;
                                            break;
                                        case 303002:
                                            zv7.b("[initEngine] errorCode: ", i, ", 参数错误", "MultiModalEngineProxy");
                                            p8l = zse.c;
                                            break;
                                        case 303003:
                                            zv7.b("[initEngine] errorCode: ", i, ", IDS数据返回空间不足", "MultiModalEngineProxy");
                                            p8l = dra.c;
                                            break;
                                        default:
                                            switch (i) {
                                                case 304001:
                                                    zv7.b("[initEngine] errorCode: ", i, ", 打开image embedding file失败", "MultiModalEngineProxy");
                                                    p8l = ade.c;
                                                    break;
                                                case 304002:
                                                    zv7.b("[initEngine] errorCode: ", i, ", 保存image embedding时失败", "MultiModalEngineProxy");
                                                    p8l = qbj.c;
                                                    break;
                                                default:
                                                    zv7.b("[initEngine] errorCode: ", i, ", 其它错误", "MultiModalEngineProxy");
                                                    break;
                                            }
                                    }
                            }
                    }
            }
        } else {
            zv7.b("[initEngine] errorCode: ", i, ", 同步cache到file中时，filepath为空", "MultiModalEngineProxy");
            p8l = ju2.c;
        }
        yjj.a().b(q4j.c, z8l.c, p8l, -1, str2);
    }
}
