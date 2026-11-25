package io.github.NoOne.nMLCommands;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;

public interface CompletionFormatter {
    // formats the completions from the list of the TabCompleter
    default List<String> formatCompletions(List<String> completions, @NotNull String[] args) {
        return completions.stream()
                .filter(s -> s.startsWith(args[args.length - 1].toLowerCase()))
                .collect(Collectors.toList());
    }
}
