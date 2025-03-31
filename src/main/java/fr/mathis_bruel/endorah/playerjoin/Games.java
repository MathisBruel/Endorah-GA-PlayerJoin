package fr.mathis_bruel.endorah.playerjoin;

public enum Games {
    BedWars1("/bw join bedwarsarena"),
    BedWars2("/bw join bedwarsarena2"),
    Quake1("/quake join Quake"),
    Quake2("/quake join Quake2"),
    SkyWars1("/sw join skywarsarene1"),
    SkyWars2("/sw join skywarsarene2"),
    Spleef1("/spleef join Arene"),
    Spleef2("/spleef join Arene"),
    TntRun1("/tr join Arene"),
    TntRun2("/tr join Arene2"),
    TntTag1("/tnttag join Arene1"),
    TntTag2("/tnttag join Arene2"),
    BlockParty1("/bp join Arene1"),
    BlockParty2("/bp join Arene2"),
    BedWarsLobby("/bw leave"),
    QuakeLobby("/quake leave"),
    SkyWarsLobby("/sw leave"),
    SpleefLobby("/spleef leave"),
    TntRunLobby("/tr leave"),
    TntTagLobby("/tnttag leave"),
    BlockPartyLobby("/bp leave");


    private final String command;

    Games(String command) {
        this.command = command;
    }

    public String getCommand() {
        //si c'est Spleef1 ou Spleef2
        if (this == Spleef1 || this == Spleef2) {
            Main.getInstance().addSpleef();
            return "/spleef join Arene" + Main.getInstance().getSpleef();
        }
        return command;
    }


}
