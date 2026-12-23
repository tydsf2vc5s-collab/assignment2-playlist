public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);
        System.out.println(aru);
        System.out.println(steppe);

        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Summer Rain", aru, 210); // same artist object as City Lights
        Song road = new Song("Long Road", steppe, 242);
        Song mine = new Song("YOUR NAME", steppe, 199); // TODO: put your own name here
        System.out.println(lights);
        System.out.println(rain);
        System.out.println(road);
        System.out.println(mine);
        System.out.println("Same artist object: " + (lights.getArtist() == rain.getArtist()));

        System.out.println();
        System.out.println("=== Invalid data ===");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("=== Two playlists share one song ===");
        Playlist morning = new Playlist("Morning", 5);
        Playlist travel = new Playlist("Travel", 3);
        morning.add(lights);
        morning.add(rain);
        morning.add(mine);
        travel.add(road);
        travel.add(lights); // shared song
        System.out.println("Add the same song again: " + travel.add(lights));

        morning.playAll();
        morning.playAll();
        travel.playAll();
        lights.like();
        lights.like();
        rain.like();
        System.out.println("Like a song with no plays: " + badSong.like());
        System.out.println("Like rate of City Lights: " + lights.likeRate());
        morning.printReport();
        travel.printReport();

        System.out.println("City Lights plays in Morning: " + morning.get(0).getPlays());
        System.out.println("City Lights plays in Travel:  " + travel.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == travel.get(1)));

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        System.out.println("moveUp(2): " + morning.moveUp(2));
        System.out.println("moveUp(0): " + morning.moveUp(0));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        System.out.println("Remove with a bad index: " + morning.remove(10));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("morning.get(0) is still:  " + morning.get(0));
    }
}
