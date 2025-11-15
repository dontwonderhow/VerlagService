package hdi.verlagservice.adapters.out.db.fakedb;

import hdi.verlagservice.adapters.out.db.model.AutorEntity;
import hdi.verlagservice.adapters.out.db.model.BuchEntity;
import hdi.verlagservice.adapters.out.db.model.VerlagEntity;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class Database {

    private static final String PATH_BUECHER_CSV = "/Users/gregormangelsdorf/IdeaProjects/VerlagService/src/main/resources/db/Buch.txt";
    private static final String PATH_VERLAG_CSV = "/Users/gregormangelsdorf/IdeaProjects/VerlagService/src/main/resources/db/Verlag.txt";
    private static final String PATH_AUTOREN_CSV = "/Users/gregormangelsdorf/IdeaProjects/VerlagService/src/main/resources/db/Autor.txt";

    private Map<Integer, BuchEntity> buecherMap = new ConcurrentHashMap<>();
    private Map<Integer, VerlagEntity> verlaegeMap = new ConcurrentHashMap<>();
    private Map<Integer, AutorEntity> autorenMap = new ConcurrentHashMap<>();

    public Database(){
        this.initDb();
    }

    public List<BuchEntity> getBuchEntities(){
        return null;
        // return List.copyOf(buecherMap.values().stream().map(e -> new BuchEntity(e.getBuchID(), e.getTitel(), e.getPreis(), e.getIsbn(), e.getVerlagId())).toList());
    }

    public VerlagEntity getVerlagEntityById(int id){
        final var entity = verlaegeMap.get(id);
       // return new VerlagEntity(entity.getVerlagID(), entity.getVerlagName());
        return null;
    }

    public AutorEntity getAutorById(int id){
        final var entity = autorenMap.get(id);
       return null;
      //  return new AutorEntity(entity.getAutorID(), entity.getVorname(), entity.getName(), entity.getBuchID());
    }

    private void initDb(){

        Stream<BuchEntity> buchStream;
        Stream<VerlagEntity> verlagStream;
        Stream<AutorEntity> autorStream;

        try {
         buchStream = CsvUtil.create(PATH_BUECHER_CSV, BuchEntity.class).stream();
         verlagStream = CsvUtil.create(PATH_VERLAG_CSV, VerlagEntity.class).stream();
         autorStream = CsvUtil.create(PATH_AUTOREN_CSV, AutorEntity.class).stream();

        } catch (FileNotFoundException e) {
            throw new IllegalStateException(e);
        }

      this.buecherMap = buchStream.collect(Collectors.toConcurrentMap(BuchEntity::getBuchID, Function.identity()));
      this.verlaegeMap = verlagStream.collect(Collectors.toConcurrentMap(VerlagEntity::getVerlagID, Function.identity()));
      this.autorenMap = autorStream.collect(Collectors.toConcurrentMap(AutorEntity::getAutorID, Function.identity()));
    }



}
