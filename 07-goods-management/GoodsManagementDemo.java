public class GoodsManagementDemo {
    public static void main(String[] args) {
        System.out.println("第一次测试");
        GoodsGroup applianceGroup = new GoodsGroup("家电");
        applianceGroup.add(new Goods("电视机"));
        applianceGroup.add(new Goods("电冰箱"));
        applianceGroup.add(new Goods("烤箱"));
        applianceGroup.show();

        System.out.println("*********************");
        System.out.println("第二次测试");
        GoodsGroup fruitGroup = new GoodsGroup("水果");
        fruitGroup.add(new Goods("苹果"));
        fruitGroup.add(new Goods("香蕉"));
        fruitGroup.add(new Goods("葡萄"));
        fruitGroup.show();
        System.out.println("*********************");
    }
}

class Goods {
    private final String name;
    private final String id;
    private static int goodsCount;

    public Goods(String name) {
        this.name = name;
        goodsCount++;
        this.id = "id" + goodsCount;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public static int getGoodsCount() {
        return goodsCount;
    }

    @Override
    public String toString() {
        return "货物名称：" + name + "，货物编号：" + id + "，货物库存：" + goodsCount;
    }
}

class GoodsGroup {
    private final String category;
    private final Goods[] members = new Goods[3];

    public GoodsGroup(String category) {
        this.category = category;
    }

    public void add(Goods goods) {
        for (int i = 0; i < members.length; i++) {
            if (members[i] == null) {
                members[i] = goods;
                return;
            }
        }
        System.out.println("该类别货柜已满");
    }

    public String getCategory() {
        return category;
    }

    public void show() {
        for (Goods goods : members) {
            if (goods != null) {
                System.out.println(goods);
            }
        }
    }
}
