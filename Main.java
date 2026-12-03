public class Main {
    public static void main(String[] args) {
        Turtle christmasTurtle = new Turtle();
        christmasTurtle.width(2);


        int tierCount = 3;
        double bottomTierSide = 220;
        double sideShrink = 50;
        double tierRise = 80;
        double trunkSize = 40;
        double ornamentRadius = 7;
        double ornamentStep = 2 * Math.PI * ornamentRadius / 36;
        double starSide = 50;
        int snowflakeCount = 4;
        double snowflakeSpacing = 140;

        christmasTurtle.up();
        christmasTurtle.right(90);
        christmasTurtle.forward(170);
        christmasTurtle.left(90);
        christmasTurtle.backward(trunkSize / 2);
        christmasTurtle.penColor("brown");
        christmasTurtle.down();
        for (int side = 0; side < 2; side++) {
            christmasTurtle.forward(trunkSize);
            christmasTurtle.left(90);
            christmasTurtle.forward(trunkSize);
            christmasTurtle.left(90);
        }

        christmasTurtle.up();
        christmasTurtle.backward(bottomTierSide / 2 - trunkSize / 2);
        christmasTurtle.left(90);
        christmasTurtle.forward(trunkSize);
        christmasTurtle.right(90);

        for (int tier = 0; tier < tierCount; tier++) {
            double tierSide = bottomTierSide - sideShrink * tier;

            christmasTurtle.penColor("green");
            christmasTurtle.down();
            for (int edge = 0; edge < 3; edge++) {
                christmasTurtle.forward(tierSide);
                christmasTurtle.left(120);
            }

            christmasTurtle.up();
            for (int ornament = 0; ornament < 3; ornament++) {
                christmasTurtle.forward(tierSide / 4);
                if ((tier + ornament) % 2 == 0) {
                    christmasTurtle.penColor("red");
                } else {
                    christmasTurtle.penColor("blue");
                }
                christmasTurtle.down();
                for (int segment = 0; segment < 36; segment++) {
                    christmasTurtle.forward(ornamentStep);
                    christmasTurtle.left(10);
                }
                christmasTurtle.up();
            }
            christmasTurtle.backward(3 * tierSide / 4);

            christmasTurtle.forward(sideShrink / 2);
            christmasTurtle.left(90);
            christmasTurtle.forward(tierRise);
            christmasTurtle.right(90);
        }

        christmasTurtle.forward((bottomTierSide - sideShrink * tierCount) / 2 - starSide / 2);
        christmasTurtle.left(90);
        christmasTurtle.forward(54);
        christmasTurtle.right(90);
        christmasTurtle.penColor("orange");
        christmasTurtle.down();
        for (int point = 0; point < 5; point++) {
            christmasTurtle.forward(starSide);
            christmasTurtle.right(144);
        }

        christmasTurtle.up();
        christmasTurtle.backward(185);
        christmasTurtle.left(90);
        christmasTurtle.forward(71);
        christmasTurtle.right(90);

        for (int flake = 0; flake < snowflakeCount; flake++) {
            double armLength;
            if (flake % 2 == 0) {
                armLength = 30;
                christmasTurtle.penColor("turquoise");
            } else {
                armLength = 22;
                christmasTurtle.penColor("blue");
            }

            christmasTurtle.down();
            for (int arm = 0; arm < 6; arm++) {
                christmasTurtle.forward(armLength / 2);
                christmasTurtle.left(45);
                christmasTurtle.backward(armLength / 3);
                christmasTurtle.right(90);
                christmasTurtle.forward(armLength / 3);
                christmasTurtle.backward(armLength / 3);
                christmasTurtle.left(45);
                christmasTurtle.forward(armLength / 2);
                christmasTurtle.backward(armLength);
                christmasTurtle.left(60);
            }

            christmasTurtle.up();
            christmasTurtle.forward(snowflakeSpacing);  
        }
    }
}
