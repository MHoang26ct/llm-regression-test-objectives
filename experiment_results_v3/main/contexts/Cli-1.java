package org.apache.commons.cli;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
public class CommandLine {
    private List args = new LinkedList();
    private Set options = new HashSet();
    CommandLine()
    {
    }
    public boolean hasOption(String opt)
    {
        return options.contains( resolveOption(opt));
    }
    public boolean hasOption(char opt)
    {
        return hasOption(String.valueOf(opt));
    }
    public Object getOptionObject(String opt)
    {
        String res = getOptionValue(opt);
        Option option = resolveOption(opt);
        if (option == null)
        {
            return null;
        }
        Object type = option.getType();
        return (res == null)        ? null : TypeHandler.createValue(res, type);
    }
    public Object getOptionObject(char opt)
    {
        return getOptionObject(String.valueOf(opt));
    }
    public String getOptionValue(String opt)
    {
        String[] values = getOptionValues(opt);
        return (values == null) ? null : values[0];
    }
    public String getOptionValue(char opt)
    {
        return getOptionValue(String.valueOf(opt));
    }
    public String[] getOptionValues(String opt)
    {
        Option key = resolveOption( opt );
        if (options.contains(key))
        {
            return key.getValues();
        }
        return null;
        }
    private Option resolveOption( String opt )
    {
        opt = Util.stripLeadingHyphens(opt);
        for ( Iterator it = options.iterator(); it.hasNext(); )
        {
            Option option = (Option) it.next();
            if (opt.equals(option.getOpt()))
            {
                return option;
            }
            if (opt.equals( option.getLongOpt()))
            {
                return option;
        }
        }
        return null;
    }
    public String[] getOptionValues(char opt)
    {
        return getOptionValues(String.valueOf(opt));
    }
    public String getOptionValue(String opt, String defaultValue)
    {
        String answer = getOptionValue(opt);
        return (answer != null) ? answer : defaultValue;
    }
    public String getOptionValue(char opt, String defaultValue)
    {
        return getOptionValue(String.valueOf(opt), defaultValue);
    }
    public String[] getArgs()
    {
        String[] answer = new String[args.size()];
        args.toArray(answer);
        return answer;
    }
    public List getArgList()
    {
        return args;
    }
    void addArg(String arg)
    {
        args.add(arg);
    }
    void addOption(Option opt)
    {
        options.add(opt);
    }
    public Iterator iterator()
    {
        return options.iterator();
    }
    public Option[] getOptions()
    {
        Collection processed = options;
        Option[] optionsArray = new Option[processed.size()];
        return (Option[]) processed.toArray(optionsArray);
    }
}
