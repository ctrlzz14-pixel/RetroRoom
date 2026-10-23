package utils;
public class ScreenConverterSimpleImpl
        implements ScreenConverter {
    private final int xOffset;
    private final int yOffset;
    private final double scaleCoefficient;

    public ScreenConverterSimpleImpl(
            double hRatio,
            double vRatio,
            int screenWidth,
            int screenHeight) {
        double requiredScreenWidth =
                screenHeight / vRatio * hRatio;
        if (requiredScreenWidth < screenWidth) {
            xOffset = (int) (
                    screenWidth - requiredScreenWidth
            ) / 2;
            yOffset = 0;
            scaleCoefficient = screenHeight / vRatio;
        } else {
            xOffset = 0;
            yOffset = (int) (
                    screenHeight
                            - screenWidth / hRatio * vRatio
            ) / 2;
            scaleCoefficient = screenWidth / hRatio;
        }
    }

    @Override
    public int x(double v) {
        return xOffset + d(v);
    }

    @Override
    public int y(double v) {
        return yOffset + d(v);
    }

    @Override
    public int d(double v) {
        return (int) (v * scaleCoefficient);
    }
}
