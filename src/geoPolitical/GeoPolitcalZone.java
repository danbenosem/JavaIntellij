package geoPolitical;

public class GeoPolitcalZone {

    private Zones zoneName;

    public Zones getZone(String state) {

        switch (state) {

            case "benue":
            case "fct":
            case "kogi":
            case "kwara":
            case "nasarawa":
            case "niger":
            case "plateau":
                this.zoneName = Zones.NORTH_CENTRAL;
                break;
            case "adamawa":
            case "bauchi":
            case "borno":
            case "gombe":
            case "taraba":
            case "yobe":
                this.zoneName = Zones.NORTH_EAST;
                break;

            case "kaduna":
            case "katsina":
            case "kano":
            case "kebbi":
            case "sokoto":
            case "jigawa":
            case "zamfara":
                this.zoneName = Zones.NORTH_WEST;
                break;

            case "abia":
            case "anambra":
            case "ebonyi":
            case "enugu":
            case "imo":
                this.zoneName = Zones.SOUTH_EAST;
                break;

            case "akwa-ibom":
            case "bayelsa":
            case "cross-river":
            case "delta":
            case "edo":
            case "rivers":
                this.zoneName = Zones.SOUTH_SOUTH;
                break;

            case "ekiti":
            case "lagos":
            case "osun":
            case "ondo":
            case "ogun":
            case "oyo":
                this.zoneName = Zones.SOUTH_WEST;
                break;

            default:
                this.zoneName = null;
                break;
        }


        return this.zoneName;
    }
}
