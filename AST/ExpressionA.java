package AST;

public abstract class ExpressionA extends AST {

    public abstract String toAssembly();

    public boolean isConstant() { return false; }
    public double evalNum() { throw new UnsupportedOperationException(); }
    public boolean evalBool() { throw new UnsupportedOperationException(); }

    public boolean evalAsBool() {
        try { return evalBool(); }
        catch (UnsupportedOperationException e) {
            double n = evalNum();
            return n != 0.0 && !Double.isNaN(n);
        }
    }

    public double evalAsNum() {
        try { return evalNum(); }
        catch (UnsupportedOperationException e) {
            return evalBool() ? 1.0 : 0.0;
        }
    }

    private static int castCounter = 0;

    public static String castToBool() {
        int id = castCounter++;
        String lCastN = "L_cast_num2bool_" + id;
        String lCastU = "L_cast_undef2bool_" + id;
        String lCastO = "L_cast_obj2bool_" + id;
        String lSkip  = "L_skip_castb_" + id;
        return "TypeOf\n"
             + "Case\n"
             + "Jump " + lSkip  + "\n"   // 0 bool
             + "Jump " + lCastN + "\n"   // 1 num
             + "Jump " + lSkip  + "\n"   // 2 string
             + "Jump " + lCastU + "\n"   // 3 undef
             + "Jump " + lSkip  + "\n"   // 4 cloture
             + "Jump " + lCastO + "\n"   // 5 obj
             + lCastN + ":\n"
             + "NbToBe\n"
             + "Jump " + lSkip + "\n"
             + lCastU + ":\n"
             + "Drop\n"
             + "CsteBo False\n"
             + "Jump " + lSkip + "\n"
             + lCastO + ":\n"
             + "Drop\n"
             + "CsteBo False\n"
             + lSkip + ":\n";
    }

    public static String castToNum() {
        int id = castCounter++;
        String lCastB = "L_cast_bool2num_" + id;
        String lCastU = "L_cast_undef2num_" + id;
        String lCastO = "L_cast_obj2num_" + id;
        String lSkip  = "L_skip_castn_" + id;
        return "TypeOf\n"
             + "Case\n"
             + "Jump " + lCastB + "\n"   // 0 bool
             + "Jump " + lSkip  + "\n"   // 1 num
             + "Jump " + lSkip  + "\n"   // 2 string
             + "Jump " + lCastU + "\n"   // 3 undef
             + "Jump " + lSkip  + "\n"   // 4 cloture
             + "Jump " + lCastO + "\n"   // 5 obj
             + lCastB + ":\n"
             + "BoToNb\n"
             + "Jump " + lSkip + "\n"
             + lCastU + ":\n"
             + "Drop\n"
             + "CsteNb NaN\n"
             + "Jump " + lSkip + "\n"
             + lCastO + ":\n"
             + "Drop\n"
             + "CsteNb 0.0\n"
             + lSkip + ":\n";
    }
}
