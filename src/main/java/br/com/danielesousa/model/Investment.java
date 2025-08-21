package br.com.danielesousa.model;

public record Investment(
        long id,
        long tax,
        long daysToRescue,
        long initialFunds)
{
}
